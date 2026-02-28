package ru.poteha.rent.itemstatic.option.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.option.OptionMapper;
import ru.poteha.rent.itemstatic.option.OptionRepository;
import ru.poteha.rent.itemstatic.option.model.OptionShort;


@Slf4j
@RestController
@RequestMapping("/option")
@RequiredArgsConstructor
public class OptionController {

    private final OptionRepository optionRepository;
    private final OptionMapper optionMapper;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск услуг",
            tags = "Услуги"
    )
    PagedModel<OptionShort> search(@RequestParam String q, @ParameterObject Pageable page) {
        return new PagedModel<>(optionRepository.findAll(page).map(optionMapper::toShort));
    }

}
