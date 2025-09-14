package ru.poteha.rent.boat.object.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class BoatObjectCreate {
    private String title;
    private String description;
    private List<BoatObjectOption> options;

    @Setter
    @Getter
    public static class BoatObjectOption {
        private UUID id;
    }
}
