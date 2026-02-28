package ru.poteha.rent.boats.boat.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boats.boat.BoatService;
import ru.poteha.rent.boats.boat.model.BoatCreate;
import ru.poteha.rent.boats.boat.model.BoatDetail;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatController {
    private final BoatService boatService;

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создание лодки",
            tags = "Лодки",
            authorize = "hasAuthority('OWNER')"
    )
    BoatDetail createBoat(@RequestBody @Valid BoatCreate request, @AuthenticationPrincipal UUID userId) {
        return boatService.createBoat(request, userId);
    }

}
