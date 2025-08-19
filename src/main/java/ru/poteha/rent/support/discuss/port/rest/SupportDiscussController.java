package ru.poteha.rent.support.discuss.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.support.discuss.model.SupportDiscussCreate;
import ru.poteha.rent.support.discuss.model.SupportDiscussShort;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/support")
@RequiredArgsConstructor
public class SupportDiscussController {

    @ApiOperation(
            path = "/{requestId}/discuss",
            method = RequestMethod.GET,
            description = "Обсуждение по обращению",
            tags = "Поддержка"
    )
    PagedModel<SupportDiscussShort> supportDiscuss(@PathVariable UUID requestId,
                                                   @ParameterObject Pageable page,
                                                   @AuthenticationPrincipal UUID userId) {
        return null;
    }

    @ApiOperation(
            path = "/{requestId}/discuss",
            method = RequestMethod.POST,
            description = "Отправить сообщение",
            tags = "Поддержка"
    )
    void sendMessage(@PathVariable UUID requestId,
                     @AuthenticationPrincipal UUID userId,
                     @RequestBody SupportDiscussCreate request) {

    }

    @ApiOperation(
            path = "/{requestId}/discuss/{id}",
            method = RequestMethod.GET,
            description = "Получить сообщение",
            tags = "Поддержка"
    )
    SupportDiscussShort getMessage(@PathVariable UUID requestId, @PathVariable UUID id) {
        return null;
    }


}
