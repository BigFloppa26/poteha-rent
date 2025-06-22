package ru.poteha.rent.user.port.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.model.UserDetail;
import ru.poteha.rent.user.model.UserSearch;
import ru.poteha.rent.user.model.UserShort;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @Operation(summary = "Поиск", tags = "Пользователи", security = @SecurityRequirement(name = "auth"))
    PagedModel<UserShort> search(@AuthenticationPrincipal String userId,
                                 @ParameterObject UserSearch search,
                                 @ParameterObject Pageable page) {
        return new PagedModel<>(userService.searchBy(search, UUID.fromString(userId), page));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Информация о пользователе", tags = "Пользователи", security = @SecurityRequirement(name = "auth"))
    UserDetail userById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @GetMapping("/info")
    @Operation(summary = "Информация о пользователе", tags = "Пользователи", security = @SecurityRequirement(name = "auth"))
    UserDetail userInfo(@AuthenticationPrincipal String userId) {
        return userService.getById(UUID.fromString(userId));
    }
}
