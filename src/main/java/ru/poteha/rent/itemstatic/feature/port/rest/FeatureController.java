package ru.poteha.rent.itemstatic.feature.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.feature.FeatureMapper;
import ru.poteha.rent.itemstatic.feature.FeatureToggle;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;
import ru.poteha.rent.itemstatic.feature.model.FeatureChange;

@Slf4j
@RestController
@RequestMapping("/feature")
@RequiredArgsConstructor
public class FeatureController {

    private final FeatureToggle featureToggle;
    private final FeatureMapper featureMapper;

    @ApiOperation(
            method = RequestMethod.PUT,
            description = "Создать/Изменить фичу",
            tags = "Фичи"
    )
    void changeFeature(@RequestBody @Valid FeatureChange request) {
        var feature = featureToggle.findById(request.getId()).orElseGet(Feature::new);
        featureMapper.updateFeature(feature, request);
        featureToggle.save(feature);
    }

}
