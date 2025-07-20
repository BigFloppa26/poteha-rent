package ru.poteha.rent.context.web.annotation.exceptions;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class ErrorMessage {
    private String message;
    private String redirectUrl;
}
