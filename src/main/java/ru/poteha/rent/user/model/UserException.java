package ru.poteha.rent.user.model;

import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

public class UserException extends ResponseStatusException {

    private UserException(HttpStatusCode status, String reason) {
        super(status, reason);
    }

    public static class NotFound extends UserException {
        public NotFound(MessageSourceAccessor accessor, Object... args) {
            super(HttpStatus.NOT_FOUND, accessor.getMessage("UserService.notFound", args));
        }
    }

    public static class AlreadyExists extends UserException {
        public AlreadyExists(MessageSourceAccessor accessor, Object... args) {
            super(HttpStatus.BAD_REQUEST, accessor.getMessage("UserService.alreadyExists", args));
        }
    }
}
