package ru.poteha.rent.auth.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.auth.AuthService;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.auth.model.AuthShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.context.web.annotation.AuthenticationDetails;

import java.util.UUID;
import java.util.function.Supplier;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Список",
            tags = "Авторизация"
    )
    PagedModel<@NonNull AuthShort> search(@AuthenticationPrincipal UUID userId, @ParameterObject Pageable page) {
        return new PagedModel<>(authService.searchBy(userId, page));
    }

    @ApiOperation(
            method = RequestMethod.DELETE,
            description = "Разлогин",
            tags = "Авторизация"
    )
    void revoke(@AuthenticationDetails Supplier<Auth> auth) {
        var authGet = auth.get();
        authService.revokeAll(authGet.getId(), authGet.getUser().getId());
    }

    @ApiOperation(
            path = "/{id}",
            method = RequestMethod.DELETE,
            description = "Разлогин",
            tags = "Авторизация"
    )
    void revokeById(@PathVariable UUID id, @AuthenticationPrincipal UUID userId) {
        authService.revokeById(id, userId);
    }

}
