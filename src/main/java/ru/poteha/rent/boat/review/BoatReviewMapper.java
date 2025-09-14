package ru.poteha.rent.boat.review;

import ru.poteha.rent.boat.review.impl.jpa.BoatReview;
import ru.poteha.rent.boat.review.model.BoatReviewShort;

public interface BoatReviewMapper {
    BoatReviewShort toShort(BoatReview model);
}
