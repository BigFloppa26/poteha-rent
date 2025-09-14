package ru.poteha.rent.itemstatic.option;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.itemstatic.option.model.OptionCreate;
import ru.poteha.rent.itemstatic.option.model.OptionDetail;
import ru.poteha.rent.itemstatic.option.model.OptionSearch;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

import java.util.UUID;

public interface OptionService {
    OptionDetail getById(UUID id);

    OptionShort create(OptionCreate model);

    OptionShort modify(UUID id, OptionCreate model);

    Page<OptionShort> searchBy(OptionSearch search, Pageable page);
}
