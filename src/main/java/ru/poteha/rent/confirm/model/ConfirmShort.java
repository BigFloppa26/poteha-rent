package ru.poteha.rent.confirm.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class ConfirmShort {
    @Schema(description = "Идентификатор кода подтверждения")
    private UUID id;
    @Schema(description = "Адрес для перехода")
    private String url;
    @Schema(description = "Подтверждено")
    private boolean confirmed;
    @Schema(description = "Срок жизни кода")
    private LocalDateTime expiresIn;
    @Schema(description = "Количество попыток")
    private int attempts;
}
