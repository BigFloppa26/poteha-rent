package ru.poteha.rent.boat.object.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class BoatObjectShort {
    private UUID id;
    private String title;
    private String description;
    private List<BoatObjectOptionShort> options;

    @Setter
    @Getter
    public static class BoatObjectOptionShort {
        private UUID id;
        private String name;

    }
}
