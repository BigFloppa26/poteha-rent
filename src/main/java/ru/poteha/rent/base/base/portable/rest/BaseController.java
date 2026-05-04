package ru.poteha.rent.base.base.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.base.base.BaseService;
import ru.poteha.rent.base.base.model.*;
import ru.poteha.rent.base.base.model.BaseModify.BaseUpdate;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.context.web.annotation.AuthenticationRoles;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class BaseController {

    private final BaseService baseService;

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создание базы",
            tags = "Лодочная база",
            authorize = "hasAuthority('OWNER')"
    )
    BaseDetail create(@RequestBody @Valid BaseCreate request, @AuthenticationPrincipal UUID userId) {
        return baseService.createBase(request, userId);
    }

    @ApiOperation(
            path = "/search",
            method = RequestMethod.GET,
            description = "Получение баз по фильтрам",
            tags = "Лодочная база"
    )
    List<BaseShort> findBasesByFilters(@ParameterObject @Valid BaseSearch search) {
        return baseService.findBasesBySearch(search);
    }

    @ApiOperation(
            path = "/{baseId}",
            method = RequestMethod.GET,
            description = "Получение информации о базе",
            tags = "Лодочная база"
    )
    BaseDetail searchBase(@PathVariable UUID baseId, @AuthenticationRoles List<Role> roles) {
        return baseService.searchBaseById(baseId, roles);
    }

    @ApiOperation(
            path = "/{baseId}",
            method = RequestMethod.PUT,
            description = "Обновление базы",
            tags = "Лодочная база",
            authorize = "hasAuthority('OWNER')"
    )
    void updateBase(@PathVariable UUID baseId, @RequestBody @Valid BaseUpdate request) {
        baseService.updateBase(baseId, request);
    }
}