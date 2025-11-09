package ru.poteha.rent.auth.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.With;

@Getter
@AllArgsConstructor
public class AuthRefresh {
    @NotBlank
    @Schema(description = "Рефреш токен")
    @With
    private final String refreshToken;
}
