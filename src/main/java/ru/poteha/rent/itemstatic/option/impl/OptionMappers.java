package ru.poteha.rent.itemstatic.option.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.itemstatic.option.OptionMapper;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;
import ru.poteha.rent.itemstatic.option.model.OptionCreate;
import ru.poteha.rent.itemstatic.option.model.OptionDetail;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

@Slf4j
@Component
@RequiredArgsConstructor
class OptionMappers implements OptionMapper {
    @Override
    public OptionShort toShort(Option option) {
        var target = new OptionShort();
        target.setId(option.getId());
        target.setName(option.getName());
        return target;
    }

    @Override
    public OptionDetail toDetail(Option option) {
        var target = new OptionDetail();
        target.setId(option.getId());
        target.setName(option.getName());
        target.setEnabled(option.isEnabled());
        return target;
    }

    @Override
    public Option fromCreate(OptionCreate model) {
        var target = new Option();
        target.setEnabled(model.isEnabled());
        target.setName(model.getName());
        return target;
    }

    void update(Option option, OptionCreate model) {
        option.setEnabled(model.isEnabled());
        option.setName(model.getName());
    }
}
