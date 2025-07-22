package ru.poteha.rent.itemstatic.region;

import ru.poteha.rent.itemstatic.region.impl.jpa.Region;
import ru.poteha.rent.itemstatic.region.model.RegionShort;

public interface RegionMappers {

    RegionShort toShort(Region region);
}
