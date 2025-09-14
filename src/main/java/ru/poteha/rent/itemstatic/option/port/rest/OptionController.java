package ru.poteha.rent.itemstatic.option.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.option.OptionService;
import ru.poteha.rent.itemstatic.option.model.OptionCreate;
import ru.poteha.rent.itemstatic.option.model.OptionDetail;
import ru.poteha.rent.itemstatic.option.model.OptionSearch;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/option")
@RequiredArgsConstructor
public class OptionController {

    private final OptionService optionService;

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создать новую услугу",
            authorize = "hasAuthority('ADMIN')",
            tags = "Услуги"
    )
    OptionShort create(@RequestBody OptionCreate request) {
        return optionService.create(request);
    }

    @ApiOperation(
            path = "/{id}",
            method = RequestMethod.PUT,
            description = "Редактировать услугу",
            authorize = "hasAuthority('ADMIN')",
            tags = "Услуги"
    )
    OptionShort modify(@PathVariable UUID id, @RequestBody OptionCreate request) {
        return optionService.modify(id, request);
    }

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск услуг",
            tags = "Услуги"
    )
    PagedModel<OptionShort> search(@ParameterObject OptionSearch search, @ParameterObject Pageable page) {
        return new PagedModel<>(optionService.searchBy(search, page));
    }

    @ApiOperation(
            path = "/{id}",
            method = RequestMethod.GET,
            description = "Детальная информация",
            authorize = "hasAuthority('ADMIN')",
            tags = "Услуги"
    )
    OptionDetail optionById(@PathVariable UUID id) {
        return optionService.getById(id);
    }

}
