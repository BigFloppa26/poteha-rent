package ru.poteha.rent.context.web;

import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import ru.poteha.rent.auth.AuthService;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

@Slf4j
@Configuration
@SecurityScheme(
        name = "auth",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, AuthService authService) throws Exception {
        http.addFilterBefore(authService::jwtFilter, UsernamePasswordAuthenticationFilter.class);
        http.cors(AbstractHttpConfigurer::disable);
        http.csrf(AbstractHttpConfigurer::disable);
        //
        http.authorizeHttpRequests(request -> request
                .requestMatchers("/login", "/docs/**", "/actuator/**").permitAll()
                .anyRequest().authenticated()
        );
        //
        http.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );
        //
        http.exceptionHandling(except -> except
                .authenticationEntryPoint(authService::failure)
                .accessDeniedHandler(authService::failure)
        );
        //
        http.oauth2Login(login -> login
                .successHandler(authService::authenticate)
                .failureHandler(authService::failure)
        );
        //
        http.formLogin(login -> login
                .successHandler(authService::authenticate)
                .failureHandler(authService::failure)
        );
        //
        http.logout(logout -> logout
                .logoutSuccessHandler(authService::logout)
        );
        return http.build();
    }

    @Bean
    RSASSAVerifier rsassaVerifier(@Value("${spring.security.jwt.public}") RSAPublicKey publicKey) {
        return new RSASSAVerifier(publicKey);
    }

    @Bean
    JWSSigner jwssigner(@Value("${spring.security.jwt.private}") RSAPrivateKey privateKey) {
        return new RSASSASigner(privateKey);
    }

    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("*"); // Replace with your frontend origin
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        source.registerCorsConfiguration("/**", config);
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(new CorsFilter(source));
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE); // Ensure high precedence
        return bean;
    }

}
