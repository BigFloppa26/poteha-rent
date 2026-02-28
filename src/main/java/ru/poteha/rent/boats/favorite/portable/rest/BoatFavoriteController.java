package ru.poteha.rent.boats.favorite.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boats.favorite.BoatFavoriteService;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatFavoriteController {

    private final BoatFavoriteService boatFavoriteService;

    @ApiOperation(
            path = "/{boatId}/favorite",
            method = RequestMethod.PUT,
            description = "Добавление в избранные",
            tags = "Лодки"
    )
    void addFavorite(@PathVariable UUID boatId, @AuthenticationPrincipal UUID userId) {
        boatFavoriteService.addBoatFavorite(boatId, userId);
    }


    @ApiOperation(
            path = "/{boatId}/favorite",
            method = RequestMethod.DELETE,
            description = "Добавление в избранные",
            tags = "Лодки"
    )
    void removeFavorite(@PathVariable UUID boatId, @AuthenticationPrincipal UUID userId) {
        boatFavoriteService.removeBoatFavorite(boatId, userId);
    }

}
