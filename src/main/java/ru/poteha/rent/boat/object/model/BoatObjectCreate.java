package ru.poteha.rent.boat.object.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class BoatObjectCreate {
    private String name;
    private UUID pointId;
    private String description;
    private List<BoatObjectOption> options;

    @Setter
    @Getter
    public static class BoatObjectOption {
        @NotBlank
        private String optionId;
    }
}
