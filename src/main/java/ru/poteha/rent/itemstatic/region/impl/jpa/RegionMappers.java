package ru.poteha.rent.itemstatic.region.impl.jpa;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.itemstatic.region.model.RegionShort;

@Slf4j
@Component
@RequiredArgsConstructor
public class RegionMappers implements ru.poteha.rent.itemstatic.region.RegionMappers {

    @Override
    public RegionShort toShort(Region region) {
        return RegionShort.builder()
                .id(region.getId())
                .name(region.getName())
                .country(region.getCountry())
                .build();
    }
}
