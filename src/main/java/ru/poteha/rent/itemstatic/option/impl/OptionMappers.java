package ru.poteha.rent.itemstatic.option.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.itemstatic.option.OptionMapper;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

@Slf4j
@Component
@RequiredArgsConstructor
public class OptionMappers implements OptionMapper {
    @Override
    public OptionShort toShort(Option option) {
        var target = new OptionShort();
        target.setName(option.getName());
        target.setId(option.getId());
        return target;
    }
}
