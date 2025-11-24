package ru.poteha.rent.auth.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class AuthException extends ErrorResponseException {
    private AuthException(HttpStatusCode status) {
        super(status);
    }

    public static class NotFound extends AuthException {
        public NotFound() { super(HttpStatus.BAD_REQUEST);}
    }

    public static class Enabled extends AuthException {
        public Enabled() { super(HttpStatus.BAD_REQUEST);}
    }

    public static class Failed extends AuthException {
        public Failed() { super(HttpStatus.UNAUTHORIZED);}
    }
}
