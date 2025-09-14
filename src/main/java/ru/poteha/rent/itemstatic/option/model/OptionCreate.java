package ru.poteha.rent.itemstatic.option.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OptionCreate {
    @NotBlank
    private String name;
    @NotNull
    private boolean enabled;
}
