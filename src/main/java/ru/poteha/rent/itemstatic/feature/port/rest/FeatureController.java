package ru.poteha.rent.itemstatic.feature.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.itemstatic.feature.FeatureMapper;
import ru.poteha.rent.itemstatic.feature.FeatureToggle;

@Slf4j
@RestController
@RequestMapping("/feature")
@RequiredArgsConstructor
public class FeatureController {

    private final FeatureToggle featureToggle;
    private final FeatureMapper featureMapper;

}
