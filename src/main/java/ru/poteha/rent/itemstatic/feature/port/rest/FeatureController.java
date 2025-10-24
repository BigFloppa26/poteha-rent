package ru.poteha.rent.itemstatic.feature.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.feature.FeatureToggle;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;

import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/feature")
@RequiredArgsConstructor
public class FeatureController {

    private final FeatureToggle featureToggle;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск",
            tags = "Фичи",
            authorize = "hasAuthority('ADMIN')"
    )
    Map<String, Boolean> features() {
        return featureToggle.findAll().stream().collect(Collectors.toMap(Feature::getId, Feature::isFlag));
    }

}
