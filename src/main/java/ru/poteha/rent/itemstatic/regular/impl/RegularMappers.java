package ru.poteha.rent.itemstatic.regular.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.itemstatic.regular.RegularMapper;
import ru.poteha.rent.itemstatic.regular.impl.jpa.Regular;
import ru.poteha.rent.itemstatic.regular.model.RegularShort;

@Slf4j
@Component
@RequiredArgsConstructor
public class RegularMappers implements RegularMapper {
    @Override
    public RegularShort toShort(Regular regular) {
        var target = new RegularShort();
        target.setValue(regular.getValue());
        target.setId(regular.getId());
        return target;
    }
}
