package ru.poteha.rent.boats.boat;

import ru.poteha.rent.boats.boat.model.BoatCreate;
import ru.poteha.rent.boats.boat.model.BoatDetail;

import java.util.UUID;

public interface BoatService {
    BoatDetail createBoat(BoatCreate create, UUID ownerId);
}
