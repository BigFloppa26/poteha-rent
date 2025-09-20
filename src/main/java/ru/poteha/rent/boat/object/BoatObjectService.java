package ru.poteha.rent.boat.object;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.boat.object.model.BoatObjectSearch;
import ru.poteha.rent.boat.object.model.BoatObjectShort;

import java.util.UUID;

public interface BoatObjectService {
    void createObject(UUID userId, BoatObjectCreate model);

    Page<BoatObjectShort> searchBy(UUID userId, BoatObjectSearch search, Pageable page);
}
