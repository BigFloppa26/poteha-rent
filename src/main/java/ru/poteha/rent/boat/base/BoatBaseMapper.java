package ru.poteha.rent.boat.base;

import ru.poteha.rent.boat.base.impl.jpa.BoatBase;
import ru.poteha.rent.boat.base.model.BoatBaseDetail;

public interface BoatBaseMapper {
    BoatBaseDetail toDetail(BoatBase entity);
}
