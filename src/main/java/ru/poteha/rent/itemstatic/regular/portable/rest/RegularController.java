package ru.poteha.rent.itemstatic.regular.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.regular.RegularMapper;
import ru.poteha.rent.itemstatic.regular.RegularRepository;
import ru.poteha.rent.itemstatic.regular.model.RegularShort;

@Slf4j
@RestController
@RequestMapping("/regular")
@RequiredArgsConstructor
public class RegularController {

    private final RegularRepository regularRepository;
    private final RegularMapper regularMapper;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск",
            tags = "Константы",
            authorize = "hasAuthority('ADMIN')"
    )
    PagedModel<RegularShort> search(@RequestParam String q, @ParameterObject Pageable page) {
        return new PagedModel<>(regularRepository.findAll(page).map(regularMapper::toShort));
    }

}
