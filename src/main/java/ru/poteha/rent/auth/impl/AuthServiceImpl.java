package ru.poteha.rent.auth.impl;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.auth.AuthRepository;
import ru.poteha.rent.auth.AuthService;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.auth.model.*;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.notification.model.NotificationCreate;
import ru.poteha.rent.notification.model.NotificationType;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.impl.jpa.User;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.text.ParseException;
import java.time.*;
import java.util.Date;
import java.util.UUID;
import java.util.function.Consumer;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final RSASSAVerifier rsassaVerifier;
    private final AuthRepository authRepository;
    private final ConfirmService confirmService;
    private final ObjectMapper objectMapper;
    private final UserService userService;
    private final AuthMappers authMapper;
    private final JWSSigner jwssigner;

    @Value("${spring.security.jwt.expires}")
    protected Duration expires;

    @Override
    public void revokeAll(UUID id, UUID userId) {
        if (authRepository.removeByNotId(id, userId) == 0)
            throw new AuthException.NotFound();
    }

    @Override
    public void revokeById(UUID id, UUID userId) {
        if (authRepository.removeById(id, userId) == 0)
            throw new AuthException.NotFound();
    }

    @Override
    public Page<@NonNull AuthShort> searchBy(UUID userId, Pageable page) {
        return authRepository.findByUserId(userId, page).map(authMapper::toShort);
    }

    @Override
    @Transactional
    public AuthToken updateAccessToken(AuthRefresh refresh, String userAgent) {
        var auth = authRepository.findById(refresh.getRefreshToken()).orElseThrow(AuthException.Failed::new);
        if (!auth.getUserAgent().equalsIgnoreCase(userAgent))
            throw new BadCredentialsException("Ошибка проверки прав");
        if (!auth.getUser().isEnabled())
            throw new DisabledException("Пользователь деактивирован");
        authRepository.save(auth);
        return createToken(auth);
    }

    @Override
    public AuthToken createAccessToken(AuthCreate model) {
        var auth = authMapper.fromCreate(model);
        if (!auth.getUser().isEnabled())
            throw new DisabledException("Пользователь деактивирован");
        return createToken(authRepository.save(auth));
    }

    @Override
    public void jwtFilter(HttpServletRequest rq, HttpServletResponse rp, FilterChain chain) {
        try {
            authorizationBearer(rq, accessToken -> {
                var auth = createAuthentication(accessToken);
                SecurityContextHolder.getContext().setAuthentication(auth);
            });
            chain.doFilter(rq, rp);
        } catch (BadCredentialsException e) {
            failure(rq, rp, e);
        } catch (Exception e) {
            failure(rq, rp, new BadCredentialsException(e.getMessage()));
        }
    }

    @Override
    public void jwtFilter(ServletRequest rq, ServletResponse rp, FilterChain chain) {
        this.jwtFilter((HttpServletRequest) rq, (HttpServletResponse) rp, chain);
    }

    @Override
    public void authenticate(HttpServletRequest rq, HttpServletResponse rp, Authentication auth) {
        if (auth instanceof UsernamePasswordAuthenticationToken token)
            authenticateUsernamePasswordToken(rq, rp, token);

        if (auth instanceof OAuth2AuthenticationToken token)
            authenticateOAuth2Token(rq, rp, token);
    }

    @Override
    public void failure(HttpServletRequest rq, HttpServletResponse rp, RuntimeException except) {
        if (except instanceof BadCredentialsException badCredentialsException)
            if (badCredentialsException.getAuthenticationRequest() != null)
                userService.addFailedPasswordAttempt(badCredentialsException.getAuthenticationRequest().getName());
        failureHandle(rp, except);
    }

    @Override
    public void logout(HttpServletRequest rq, HttpServletResponse rp, Authentication authentication) {
        authorizationBearer(rq, accessToken -> {
            var jti = (String) createAuthentication(accessToken).getCredentials();
            authRepository.removeByJti(jti);
        });
    }

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        return userService.loadByUsername(username);
    }

    void authenticateUsernamePasswordToken(HttpServletRequest rq, HttpServletResponse rp,
                                           UsernamePasswordAuthenticationToken token) {
        var user = (User) token.getPrincipal();
        if (!user.isEnabled())
            throw new DisabledException("Пользователь деактивирован");
        user.setFailedPwdAttempts(null);
        authenticateUser(rq, rp, user);
    }

    void authenticateOAuth2Token(HttpServletRequest rq, HttpServletResponse rp, OAuth2AuthenticationToken token) {
        authenticateUser(rq, rp, userService.importOAuth2(token.getPrincipal()));
    }

    void authenticateUser(HttpServletRequest rq, HttpServletResponse rp, User user) {
        authenticate(rq, rp, authMapper.toCreate(rq, user), user);
    }

    void authenticate(HttpServletRequest rq, HttpServletResponse rp, AuthCreate authModel, User authUser) {
        handle(rp, confirmService.generateAndSend(authUser.isConfirmAuth(), () -> {
            var confirm = new ConfirmCreate(getOriginOrEmpty(rq) + "/auth/token", authModel);
            confirm.setNotification(NotificationCreate.builder()
                    .recipient(authUser.getUsername())
                    .template("authenticateUsr.ftl")
                    .type(NotificationType.EMAIL)
                    .header("Вход")
                    .build());
            return confirm;
        }));
    }

    void failureHandle(HttpServletResponse rp, RuntimeException except) {
        handle(rp, ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, except.getLocalizedMessage()));
    }

    void handle(HttpServletResponse rp, Object payload) {
        rp.setContentType("application/json;charset=UTF-8");
        if (payload instanceof ProblemDetail pd)
            rp.setStatus(pd.getStatus());
        try (var sos = rp.getOutputStream()) {
            sos.write(objectMapper.writeValueAsBytes(payload));
        } catch (IOException e) {
            throw new AccessDeniedException(e.getLocalizedMessage());
        }
    }

    JWTClaimsSet validateJwt(String bearerToken) throws BadCredentialsException {
        try {
            var signedJWT = SignedJWT.parse(bearerToken);
            var expirationDate = signedJWT.getJWTClaimsSet().getExpirationTime();

            if (expirationDate == null || expirationDate.before(new Date())) {
                throw new BadCredentialsException("Срок действия токена истек");
            }
            if (!signedJWT.verify(rsassaVerifier)) {
                throw new BadCredentialsException("Недействительная подпись токена");
            }

            return signedJWT.getJWTClaimsSet();
        } catch (JOSEException | ParseException e) {
            throw new BadCredentialsException("Ошибка при обработке токена: " + e.getMessage());
        }
    }

    Authentication createAuthentication(String bearerToken) {
        return authMapper.toAuthentication(authRepository::findByJtiAndUserId, () -> validateJwt(bearerToken));
    }

    AuthToken createToken(Auth auth) {
        var current = new Date(Instant.now().plus(expires).toEpochMilli());
        return authMapper.toAuthToken(auth, current.getTime(), () -> {
            var jwt = authMapper.toSignedJWT(auth, current);
            try {
                jwt.sign(jwssigner);
            } catch (JOSEException e) {
                throw new AccessDeniedException("Ошибка при создании сессии", e);
            }
            return jwt.serialize();
        });
    }

    void authorizationBearer(HttpServletRequest rq, Consumer<String> consumer) {
        var header = rq.getHeader(HttpHeaders.AUTHORIZATION);
        if (header != null && header.startsWith("Bearer "))
            consumer.accept(header.substring(7));
    }

    String getOriginOrEmpty(HttpServletRequest rq) {
        return rq.getHeader(HttpHeaders.ORIGIN) != null ? rq.getHeader(HttpHeaders.ORIGIN) : "";
    }
}