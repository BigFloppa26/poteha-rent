package ru.poteha.rent.base.message.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class BaseMessageException extends ErrorResponseException {
    BaseMessageException(HttpStatusCode status) {
        super(status);
    }

    public static class NotFound extends BaseMessageException {
        public NotFound() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class WrongBase extends BaseMessageException {
        public WrongBase() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class NotOwnerBase extends BaseMessageException {
        public NotOwnerBase() {
            super(HttpStatus.FORBIDDEN);
        }
    }
}
