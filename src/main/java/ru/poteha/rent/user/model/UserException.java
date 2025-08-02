package ru.poteha.rent.user.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

public class UserException extends ResponseStatusException {
    public UserException(HttpStatusCode status, String reason) {
        super(status, reason);
    }

    public static UserException notFound() {
        return new UserException(HttpStatus.NOT_FOUND, "Пользователь не найден");
    }

    public static UserException alreadyExists() {
        return new UserException(HttpStatus.BAD_REQUEST, "Пользователь уже существует");
    }
}
