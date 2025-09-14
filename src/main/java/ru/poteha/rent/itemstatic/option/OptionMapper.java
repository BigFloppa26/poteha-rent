package ru.poteha.rent.itemstatic.option;

import ru.poteha.rent.itemstatic.option.impl.jpa.Option;
import ru.poteha.rent.itemstatic.option.model.OptionCreate;
import ru.poteha.rent.itemstatic.option.model.OptionDetail;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

public interface OptionMapper {
    OptionShort toShort(Option option);

    OptionDetail toDetail(Option option);

    Option fromCreate(OptionCreate model);
}
