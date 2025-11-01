package ru.poteha.rent.boat.liked.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.boat.liked.BoatLikedService;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatLikedController {
    private final BoatLikedService boatLikedService;

    @ApiOperation(
            path = "/{boatId}/liked",
            method = RequestMethod.PUT,
            tags = "Лодки"
    )
    void putBoatLike(@PathVariable UUID boatId, @AuthenticationPrincipal UUID userId) {
        boatLikedService.putBoatLike(boatId, userId);
    }

    @ApiOperation(
            path = "/base/{baseId}/liked",
            method = RequestMethod.PUT,
            tags = "Лодки"
    )
    void putBaseLike(@PathVariable UUID baseId, @AuthenticationPrincipal UUID userId) {
        boatLikedService.putBaseLike(baseId, userId);
    }

    @ApiOperation(
            path = "/base/{baseId}/liked",
            method = RequestMethod.DELETE,
            tags = "Лодки"
    )
    void removeBaseLike(@PathVariable UUID baseId, @AuthenticationPrincipal UUID userId) {
        boatLikedService.removeBaseLike(baseId, userId);
    }

    @ApiOperation(
            path = "/{boatId}/liked",
            method = RequestMethod.DELETE,
            tags = "Лодки"
    )
    void removeBoatLike(@PathVariable UUID boatId, @AuthenticationPrincipal UUID userId) {
        boatLikedService.removeBoatLike(boatId, userId);
    }
}
