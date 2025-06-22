package ru.poteha.rent.auth.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AuthRefresh {
    @NotBlank
    private String refreshToken;
}
