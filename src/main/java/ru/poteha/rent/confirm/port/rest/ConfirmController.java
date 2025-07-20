package ru.poteha.rent.confirm.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCode;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/confirm")
@RequiredArgsConstructor
public class ConfirmController {

    private final ConfirmService confirmService;

    @ApiOperation(
            value = "/consume",
            method = RequestMethod.PUT,
            description = "Проверка кода подтверждения",
            tags = "Подтверждение"
    )
    ConfirmShort consume(@RequestBody @Valid ConfirmCode request) {
        return confirmService.consume(request);
    }

    @ApiOperation(
            value = "/{confirmId}",
            method = RequestMethod.GET,
            description = "Подтвердить: Проверка кода подтверждения",
            tags = "Подтверждение"
    )
    void consumeConfirm(@PathVariable UUID confirmId) {
        confirmService.getPayload(confirmId, ConfirmCode.class);
    }
}
