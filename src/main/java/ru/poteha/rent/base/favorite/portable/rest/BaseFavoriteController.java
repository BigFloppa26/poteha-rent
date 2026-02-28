package ru.poteha.rent.base.favorite.portable.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.base.favorite.BaseFavoriteService;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class BaseFavoriteController {

    private final BaseFavoriteService baseFavoriteService;

    @ApiOperation(
            path = "/{baseId}/favorite",
            method = RequestMethod.PUT,
            description = "Добавление в избранные",
            tags = "Лодочная база"
    )
    void addFavorite(@PathVariable UUID baseId, @AuthenticationPrincipal UUID userId) {
        baseFavoriteService.addBaseFavorite(baseId, userId);
    }

    @ApiOperation(
            path = "/{baseId}/favorite",
            method = RequestMethod.DELETE,
            description = "Удаление из избранных",
            tags = "Лодочная база"
    )
    void removeFavorite(@PathVariable UUID baseId, @AuthenticationPrincipal UUID userId) {
        baseFavoriteService.removeBaseFavorite(baseId, userId);
    }

}
