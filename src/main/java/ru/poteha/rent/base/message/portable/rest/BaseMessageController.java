package ru.poteha.rent.base.message.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.base.message.BaseMessageService;
import ru.poteha.rent.base.message.model.BaseMessageCreate;
import ru.poteha.rent.base.message.model.BaseMessageShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class BaseMessageController {
    private final BaseMessageService baseMessageService;

    @ApiOperation(
            path = "/{baseId}/message",
            method = RequestMethod.GET,
            description = "Просмотр отзывов",
            tags = "Лодочная база"
    )
    PagedModel<BaseMessageShort> messageByBaseId(@PathVariable UUID baseId, @ParameterObject Pageable page) {
        return new PagedModel<>(baseMessageService.getByBaseId(baseId, page));
    }

    @ApiOperation(
            path = "/{baseId}/message",
            method = RequestMethod.POST,
            description = "Написать отзыв",
            tags = "Лодочная база"
    )
    void sendMessage(@PathVariable UUID baseId,
                     @AuthenticationPrincipal UUID userId,
                     @RequestBody @Valid BaseMessageCreate request) {
        baseMessageService.sendMessage(baseId, userId, request);
    }

    @ApiOperation(
            path = "/{baseId}/message/{messageId}/reply",
            method = RequestMethod.PUT,
            description = "Ответить на отзыв",
            tags = "Лодочная база",
            authorize = "hasAuthority('OWNER')"
    )
    void replyMessage(@PathVariable UUID baseId,
                      @PathVariable UUID messageId,
                      @AuthenticationPrincipal UUID userId,
                      @RequestBody @Valid BaseMessageCreate request) {
        baseMessageService.replyMessage(baseId, messageId, userId, request);
    }
}
