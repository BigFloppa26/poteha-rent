package ru.poteha.rent.user.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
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

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск",
            tags = "Пользователи"
    )
    PagedModel<UserShort> search(@AuthenticationPrincipal String userId,
                                 @ParameterObject UserSearch search,
                                 @ParameterObject Pageable page) {
        return new PagedModel<>(userService.searchBy(search, UUID.fromString(userId), page));
    }

    @ApiOperation(
            path = "/{id}",
            method = RequestMethod.GET,
            description = "Информация о пользователе",
            tags = "Пользователи"
    )
    UserDetail userById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @ApiOperation(
            path = "/info",
            method = RequestMethod.GET,
            description = "Информация о пользователе",
            tags = "Пользователи"
    )
    UserDetail userInfo(@AuthenticationPrincipal String userId) {
        return userService.getById(UUID.fromString(userId));
    }
}
