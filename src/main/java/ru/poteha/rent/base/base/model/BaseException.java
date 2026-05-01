package ru.poteha.rent.base.base.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class BaseException extends ErrorResponseException {

    private BaseException(HttpStatusCode httpStatusCode) {super(httpStatusCode);}

    public static class NotFound extends BaseException {
        public NotFound() { super(HttpStatus.NOT_FOUND);}
    }
}
