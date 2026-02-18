package ru.poteha.rent.reserved.reserve.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;

public class ReserveException extends ErrorResponseException {
    private ReserveException(HttpStatusCode status) {
        super(status);
    }

    public static class ReserveIsBusy extends ReserveException {
        public ReserveIsBusy() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class BoatNotFound extends ReserveException {
        public BoatNotFound() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class OnlySinglePoint extends ReserveException {
        public OnlySinglePoint() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class IncorrectDateRange extends ReserveException {
        public IncorrectDateRange() {
            super(HttpStatus.BAD_REQUEST);
        }
    }

    public static class ConfirmException extends ReserveException {
        public ConfirmException() { super(HttpStatus.BAD_REQUEST); }
    }

    public static class CanceledException extends ReserveException {
        public CanceledException() { super(HttpStatus.BAD_REQUEST); }
    }
}