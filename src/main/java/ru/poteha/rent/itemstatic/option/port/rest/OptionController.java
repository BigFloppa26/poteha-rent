package ru.poteha.rent.itemstatic.option.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.option.OptionRepository;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/option")
@RequiredArgsConstructor
public class OptionController {

    private final OptionRepository optionRepository;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск услуг",
            tags = "Услуги"
    )
    Map<String, String> options(@RequestParam String q) {
        return optionRepository.searchBy(q).stream().collect(Collectors.toMap(Option::getId, Option::getName));
    }

}
