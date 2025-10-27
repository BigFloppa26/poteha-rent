package ru.poteha.rent.boat.point;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.boat.point.model.BoatPointCreate;
import ru.poteha.rent.boat.point.model.BoatPointSearch;
import ru.poteha.rent.boat.point.model.BoatPointShort;

import java.util.UUID;

public interface BoatPointService {
    BoatPointShort create(BoatPointCreate model, UUID ownerId);

    Page<BoatPointShort> searchBy(BoatPointSearch search, UUID userId, Pageable page);

    boolean isMyPoint(UUID pointId, UUID userId);
}
