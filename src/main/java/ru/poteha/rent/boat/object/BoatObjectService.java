package ru.poteha.rent.boat.object;

import ru.poteha.rent.boat.object.model.BoatObjectCreate;

import java.util.UUID;

public interface BoatObjectService {
    void createObject(UUID userId, BoatObjectCreate model);
}
