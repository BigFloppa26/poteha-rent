package ru.poteha.rent.boat.option.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boat.option.BoatOptionService;
import ru.poteha.rent.boat.option.model.BoatOptionShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatOptionController {

    private final BoatOptionService optionService;

    @ApiOperation(
            path = "/{boatId}/option",
            method = RequestMethod.GET,
            description = "Список услуг",
            tags = "Лодки"
    )
    List<BoatOptionShort> boatOptions(@PathVariable UUID boatId) {
        return optionService.getOptionByBoatId(boatId);
    }

}
