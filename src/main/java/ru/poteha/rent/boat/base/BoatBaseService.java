package ru.poteha.rent.boat.base;

import ru.poteha.rent.boat.base.model.BoatBaseCreate;
import ru.poteha.rent.boat.base.model.BoatBaseDetail;

import java.util.UUID;

public interface BoatBaseService {
    BoatBaseDetail createBase(BoatBaseCreate create, UUID ownerId);
}
