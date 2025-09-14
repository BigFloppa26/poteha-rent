package ru.poteha.rent.boat.review;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.boat.review.model.BoatReviewCreate;
import ru.poteha.rent.boat.review.model.BoatReviewShort;

import java.util.UUID;

public interface BoatReviewService {
    void addReview(UUID boatId, UUID userId, BoatReviewCreate model);

    Page<BoatReviewShort> reviewByBoat(UUID boatId, Pageable pageable);
}
