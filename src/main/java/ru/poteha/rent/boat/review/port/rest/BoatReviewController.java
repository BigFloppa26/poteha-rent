package ru.poteha.rent.boat.review.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.boat.review.BoatReviewService;
import ru.poteha.rent.boat.review.model.BoatReviewCreate;
import ru.poteha.rent.boat.review.model.BoatReviewSearch;
import ru.poteha.rent.boat.review.model.BoatReviewShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/boat")
@RequiredArgsConstructor
public class BoatReviewController {

    private final BoatReviewService reviewService;

    @ApiOperation(
            path = "/{boatId}/review",
            method = RequestMethod.POST,
            description = "Написать комментарий",
            tags = "Лодки"
    )
    void createReview(@PathVariable UUID boatId,
                      @AuthenticationPrincipal UUID userId,
                      @RequestBody BoatReviewCreate request) {
        reviewService.addReview(boatId, userId, request);
    }

    @ApiOperation(
            path = "/{boatId}/review",
            method = RequestMethod.GET,
            description = "Просмотр комментариев",
            tags = "Лодки"
    )
    PagedModel<BoatReviewShort> reviewByBoat(@PathVariable UUID boatId, @ParameterObject Pageable page) {
        return new PagedModel<>(reviewService.reviewByBoat(boatId, page));
    }
}
