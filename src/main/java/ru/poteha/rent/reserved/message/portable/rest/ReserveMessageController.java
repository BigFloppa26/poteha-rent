package ru.poteha.rent.reserved.message.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.reserved.message.ReserveMessageService;
import ru.poteha.rent.reserved.message.model.ReserveMessageCreate;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/reserve")
@RequiredArgsConstructor
public class ReserveMessageController {

    private final ReserveMessageService reserveMessageService;

    @ApiOperation(
            path = "/{reserveId}/message",
            method = RequestMethod.POST,
            description = "Отправить сообщение",
            tags = "Аренда"
    )
    void sendMessage(@PathVariable UUID reserveId,
                     @AuthenticationPrincipal UUID userId,
                     @RequestBody @Valid ReserveMessageCreate request) {
        reserveMessageService.sendMessage(reserveId, userId, request);
    }

    @ApiOperation(
            path = "/{reserveId}/message",
            method = RequestMethod.GET,
            description = "Диалог",
            tags = "Аренда"
    )
    PagedModel<ReserveMessageShort> messagesByReserve(@PathVariable UUID reserveId,
                                                      @ParameterObject Pageable page,
                                                      @AuthenticationPrincipal UUID userId) {
        return new PagedModel<>(reserveMessageService.getByReserve(reserveId, userId, page));
    }

}
