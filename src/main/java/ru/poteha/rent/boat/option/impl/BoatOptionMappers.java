package ru.poteha.rent.boat.option.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.option.BoatOptionMapper;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;
import ru.poteha.rent.boat.option.model.BoatOptionShort;
import ru.poteha.rent.itemstatic.option.OptionMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class BoatOptionMappers implements BoatOptionMapper {
    private final OptionMapper optionMapper;

    @Override
    public BoatOptionShort toShort(BoatOption source) {
        var target = new BoatOptionShort();
        target.setId(source.getId());
        target.setOption(optionMapper.toShort(source.getOption()));
        return target;
    }
}
