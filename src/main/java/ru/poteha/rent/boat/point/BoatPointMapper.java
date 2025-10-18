package ru.poteha.rent.boat.point;

import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;
import ru.poteha.rent.boat.point.model.BoatPointShort;

public interface BoatPointMapper {
    BoatPointShort toShort(BoatPoint point);
}
