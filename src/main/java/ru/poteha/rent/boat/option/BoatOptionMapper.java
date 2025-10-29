package ru.poteha.rent.boat.option;

import ru.poteha.rent.boat.option.impl.jpa.BoatOption;
import ru.poteha.rent.boat.option.model.BoatOptionShort;

public interface BoatOptionMapper {
    BoatOptionShort toShort(BoatOption source);
}
