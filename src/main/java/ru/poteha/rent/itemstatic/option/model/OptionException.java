package ru.poteha.rent.itemstatic.option.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class OptionException extends ErrorResponseException {

    private OptionException(HttpStatusCode status) {
        super(status);
    }

    public static class NotFound extends OptionException {
        public NotFound() {
            super(HttpStatus.NOT_FOUND);
        }
    }

    public static class AlreadyExists extends OptionException {
        public AlreadyExists() {
            super(HttpStatus.BAD_REQUEST);
        }
    }
}
