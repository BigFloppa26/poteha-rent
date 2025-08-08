package ru.poteha.rent.confirm.model;

import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

public class ConfirmException extends ResponseStatusException {
    private ConfirmException(HttpStatusCode status, String reason) {
        super(status, reason);
    }

    public static class Expired extends ConfirmException {
        public Expired(MessageSourceAccessor accessor, Object... args) {
            super(HttpStatus.CONFLICT, accessor.getMessage("ConfirmService.expired", args));
        }
    }

    public static class Attempt extends ConfirmException {
        public Attempt(MessageSourceAccessor accessor, Object... args) {
            super(HttpStatus.CONFLICT, accessor.getMessage("ConfirmService.attempt", args));
        }
    }

    public static class IllegalCode extends ConfirmException {
        public IllegalCode(MessageSourceAccessor accessor, Object... args) {
            super(HttpStatus.CONFLICT, accessor.getMessage("ConfirmService.illegalCode", args));
        }
    }
}
