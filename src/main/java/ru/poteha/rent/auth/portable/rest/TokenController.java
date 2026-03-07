package ru.poteha.rent.auth.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.auth.AuthService;
import ru.poteha.rent.auth.model.AuthCreate;
import ru.poteha.rent.auth.model.AuthRefresh;
import ru.poteha.rent.auth.model.AuthToken;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCypher;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/token")
@RequiredArgsConstructor
public class TokenController {
    private final AuthService authService;
    private final ConfirmService confirmService;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Выпуск токена",
            tags = "Авторизация",
            authorize = "permitAll()"
    )
    ResponseEntity<@NonNull AuthToken> token(@ParameterObject @Valid ConfirmCypher confirm) {
        var authId = confirmService.getPayload(confirm, AuthCreate.class);
        var token = authService.createAccessToken(authId);

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, "Authorization=" + token.getRefreshToken() + "; HttpOnly")
                .body(token);
    }

    @ApiOperation(
            path = "/refresh",
            method = RequestMethod.PUT,
            description = "Перевыпуск access-token",
            tags = "Авторизация",
            authorize = "permitAll()"
    )
    ResponseEntity<@NonNull AuthToken> refresh(@CookieValue(name = "Authorization", required = false) UUID refresh,
                                               @RequestHeader(name = "User-Agent") String userAgent,
                                               @RequestBody AuthRefresh request) {
        if (refresh != null)
            request.setRefreshToken(refresh);
        var token = authService.updateAccessToken(request, userAgent);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, "Authorization=" + token.getRefreshToken() + "; HttpOnly")
                .body(token);
    }
}
