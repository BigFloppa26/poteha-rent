package ru.poteha.rent.itemstatic.region.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.region.RegionMappers;
import ru.poteha.rent.itemstatic.region.RegionRepository;
import ru.poteha.rent.itemstatic.region.model.RegionShort;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/region")
public class RegionController {

    private final RegionMappers regionMappers;
    private final RegionRepository regionRepository;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Найти регион",
            tags = "Регионы"
    )
    RegionShort getRegion(@RequestParam String name) {
        return regionMappers.toShort(regionRepository.findByName(name));
    }
}