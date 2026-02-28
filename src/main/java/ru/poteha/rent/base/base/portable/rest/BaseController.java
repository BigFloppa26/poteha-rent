package ru.poteha.rent.base.base.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.base.base.BaseService;
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.context.web.annotation.ApiOperation;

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

}
