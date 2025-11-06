package ru.poteha.rent.boats.boat;

import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.boat.model.BoatCreate;
import ru.poteha.rent.boats.boat.model.BoatDetail;

import java.util.UUID;

public interface BoatMapper {
    BoatDetail toDetail(Boat boat);

    Boat fromCreate(BoatCreate create, UUID ownerId);
}
