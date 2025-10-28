package ru.poteha.rent.auth.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class AuthCreate {
    private UUID userId;
    private String userAgent;
}
