package ru.poteha.rent.boat.review;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boat.review.impl.jpa.BoatReview;

import java.util.UUID;

public interface BoatReviewRepository extends JpaRepository<BoatReview, UUID> {
    Page<BoatReview> findByBoatId(UUID boatId, Pageable pageable);
}
