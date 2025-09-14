package ru.poteha.rent.boat.review.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.review.BoatReviewMapper;
import ru.poteha.rent.boat.review.impl.jpa.BoatReview;
import ru.poteha.rent.boat.review.model.BoatReviewCreate;
import ru.poteha.rent.boat.review.model.BoatReviewShort;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
class BoatReviewMappers implements BoatReviewMapper {
    private final EntityManager em;

    public BoatReview fromCreate(UUID boatId, UUID userId, BoatReviewCreate model) {
        var target = new BoatReview();
        target.setMessage(model.getMessage());
        target.setAuthor(em.getReference(User.class, userId));
        target.setBoat(em.getReference(BoatObject.class, boatId));
        return target;
    }

    @Override
    public BoatReviewShort toShort(BoatReview model) {
        return null;
    }
}
