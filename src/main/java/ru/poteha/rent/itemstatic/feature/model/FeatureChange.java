package ru.poteha.rent.itemstatic.feature.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class FeatureChange {
    @NotEmpty
    private UUID id;
    @NotNull
    private boolean flag;
}
