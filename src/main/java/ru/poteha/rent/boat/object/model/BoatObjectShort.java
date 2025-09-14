package ru.poteha.rent.boat.object.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class BoatObjectShort {
    private UUID id;
    private String name;
    private String description;
}
