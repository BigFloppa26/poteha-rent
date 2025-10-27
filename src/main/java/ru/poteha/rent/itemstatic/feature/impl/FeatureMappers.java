package ru.poteha.rent.itemstatic.feature.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.itemstatic.feature.FeatureMapper;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;
import ru.poteha.rent.itemstatic.feature.model.FeatureShort;

@Slf4j
@Component
@RequiredArgsConstructor
public class FeatureMappers implements FeatureMapper {
    @Override
    public FeatureShort toShort(Feature feature) {
        var target = new FeatureShort();
        target.setFlag(feature.isFlag());
        target.setId(feature.getId());
        return target;
    }
}
