package ru.poteha.rent.confirm.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

@Slf4j
@RestController
@RequestMapping("/confirm")
@RequiredArgsConstructor
public class ConfirmController {

    private final ConfirmService confirmService;

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создать",
            tags = "Админка: Подтверждение"
    )
    ConfirmShort send(@RequestBody @Valid ConfirmCreate request) {
        return confirmService.generateAndSend(true, () -> request);
    }
}
