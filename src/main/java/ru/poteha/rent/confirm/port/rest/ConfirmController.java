package ru.poteha.rent.confirm.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCode;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.context.web.CurrentAuth;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.notification.model.NotificationCreate;
import ru.poteha.rent.notification.model.NotificationType;

import java.util.UUID;
import java.util.function.Supplier;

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
            value = "/resend",
            method = RequestMethod.PUT,
            description = "Отправить код повторно",
            tags = "Подтверждение"
    )
    void resend(@RequestParam UUID confirmId, @CurrentAuth Authentication auth) {
        var user = ((Auth) ((Supplier<?>) auth.getDetails()).get()).getUser();
        var confirm = new ConfirmCreate("/user/%s/password".formatted(user.getId()), confirmId);
        confirmService.generateAndSend("CHANGE_PASSWORD", () -> {
            confirm.setNotification(NotificationCreate.builder()
                    .recipient(user.getUsername())
                    .type(NotificationType.EMAIL)
                    .template("pwdChange.ftl")
                    .header("Смена пароля")
                    .build());
            return confirm;
        });
    }
}