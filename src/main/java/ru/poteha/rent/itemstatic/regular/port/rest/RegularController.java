package ru.poteha.rent.itemstatic.regular.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.itemstatic.regular.RegularRepository;
import ru.poteha.rent.itemstatic.regular.impl.jpa.Regular;

import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/regular")
@RequiredArgsConstructor
public class RegularController {

    private final RegularRepository regularRepository;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск",
            tags = "Константы",
            authorize = "hasAuthority('ADMIN')"
    )
    Map<String, String> regulars() {
        return regularRepository.findAll().stream().collect(Collectors.toMap(Regular::getId, Regular::getValue));
    }

}
