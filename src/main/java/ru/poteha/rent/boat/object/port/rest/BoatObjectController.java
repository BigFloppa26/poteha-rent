package ru.poteha.rent.boat.object.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boat.object.BoatObjectService;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.boat.object.model.BoatObjectSearch;
import ru.poteha.rent.boat.object.model.BoatObjectShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatObjectController {
    private final BoatObjectService boatObjectService;

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создать объявление",
            authorize = "hasAuthority('OWNER')",
            tags = "Лодки"
    )
    void createBoat(@AuthenticationPrincipal UUID userId, @RequestBody @Valid BoatObjectCreate request) {
        boatObjectService.createObject(userId, request);
    }

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Поиск по объявлениям",
            tags = "Лодки"
    )
    PagedModel<BoatObjectShort> search(@ParameterObject BoatObjectSearch search,
                                       @AuthenticationPrincipal UUID userId,
                                       @ParameterObject Pageable page) {
        return new PagedModel<>(boatObjectService.searchBy(userId, search, page));
    }

}
