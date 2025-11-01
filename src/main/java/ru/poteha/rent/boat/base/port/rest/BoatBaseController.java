package ru.poteha.rent.boat.base.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boat.base.BoatBaseService;
import ru.poteha.rent.boat.base.model.BoatBaseCreate;
import ru.poteha.rent.boat.base.model.BoatBaseDetail;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatBaseController {
    private final BoatBaseService boatBaseService;

    @ApiOperation(
            path = "/base",
            method = RequestMethod.POST,
            description = "Создать лодочную базу",
            tags = "Лодки",
            authorize = "hasAuthority('OWNER')"
    )
    BoatBaseDetail create(@RequestBody @Valid BoatBaseCreate request, @AuthenticationPrincipal UUID userId) {
        return boatBaseService.createBase(request, userId);
    }
}
