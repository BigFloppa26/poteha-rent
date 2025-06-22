package ru.poteha.rent.auth.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Setter
@Getter
public class AuthShort {
    protected UUID id;
    protected Instant lastUse;
}
