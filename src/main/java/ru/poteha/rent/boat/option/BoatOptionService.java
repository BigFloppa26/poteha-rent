package ru.poteha.rent.boat.option;

import ru.poteha.rent.boat.option.model.BoatOptionShort;

import java.util.List;
import java.util.UUID;

public interface BoatOptionService {
    List<BoatOptionShort> getOptionByBoatId(UUID boatId);
}
