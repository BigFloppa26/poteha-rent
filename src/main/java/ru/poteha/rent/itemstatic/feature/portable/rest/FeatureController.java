package ru.poteha.rent.itemstatic.feature.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.feature.FeatureMapper;
import ru.poteha.rent.itemstatic.feature.FeatureToggle;
import ru.poteha.rent.itemstatic.feature.model.FeatureShort;


@Slf4j
@RestController
@RequestMapping("/feature")
@RequiredArgsConstructor
public class FeatureController {

    private final FeatureToggle featureToggle;
    private final FeatureMapper featureMapper;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск",
            tags = "Фичи",
            authorize = "hasAuthority('ADMIN')"
    )
    PagedModel<FeatureShort> search(@RequestParam String q, @ParameterObject Pageable page) {
        return new PagedModel<>(featureToggle.findAll(page).map(featureMapper::toShort));
    }

}
