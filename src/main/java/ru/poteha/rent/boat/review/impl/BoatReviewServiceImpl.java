package ru.poteha.rent.boat.review.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.object.BoatObjectRepository;
import ru.poteha.rent.boat.review.BoatReviewRepository;
import ru.poteha.rent.boat.review.BoatReviewService;
import ru.poteha.rent.boat.review.model.BoatReviewCreate;
import ru.poteha.rent.boat.review.model.BoatReviewShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatReviewServiceImpl implements BoatReviewService {
    private final BoatObjectRepository boatRepository;

    private final BoatReviewRepository reviewRepository;
    private final BoatReviewMappers reviewMapper;

    @Override
    @Transactional
    public void addReview(UUID boatId, UUID userId, BoatReviewCreate model) {
        if (!boatRepository.existsById(boatId))
            throw new RuntimeException("Boat with id " + boatId + " does not exist");

        reviewRepository.save(reviewMapper.fromCreate(boatId, userId, model));
    }

    @Override
    public Page<BoatReviewShort> reviewByBoat(UUID boatId, Pageable pageable) {
        return reviewRepository.findByBoatId(boatId, pageable).map(reviewMapper::toShort);
    }
}
