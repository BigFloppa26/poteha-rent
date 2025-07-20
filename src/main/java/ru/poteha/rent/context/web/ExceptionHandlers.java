package ru.poteha.rent.context.web;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.context.web.annotation.exceptions.ErrorMessage;
import ru.poteha.rent.context.web.annotation.exceptions.confirm.ConfirmationCodeExpiredException;
import ru.poteha.rent.context.web.annotation.exceptions.confirm.IncorrectCodeException;
import ru.poteha.rent.context.web.annotation.exceptions.confirm.TooManyAttemptsException;

import java.util.function.Supplier;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionHandlers {

    @ExceptionHandler(ConfirmationCodeExpiredException.class)
    public ResponseEntity<ErrorMessage> handleConfirmationCodeExpiredException() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        var user = ((Auth) ((Supplier<?>) auth.getDetails()).get()).getUser();
        var errorMessage = ErrorMessage.builder()
                .message("Введённый код просрочен")
                .redirectUrl("/user/%s/password".formatted(user.getId()))
                .build();
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IncorrectCodeException.class)
    public ResponseEntity<ErrorMessage> handleIncorrectCodeException() {
        var errorMessage = ErrorMessage.builder()
                .message("Некорректный код")
                .redirectUrl("/confirm/consume")
                .build();
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TooManyAttemptsException.class)
    public ResponseEntity<ErrorMessage> handleTooManyAttemptsException() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        var user = ((Auth) ((Supplier<?>) auth.getDetails()).get()).getUser();
        var errorMessage = ErrorMessage.builder()
                .message("Превышено число попыток")
                .redirectUrl("/user/%s/password".formatted(user.getId()))
                .build();
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }
}
