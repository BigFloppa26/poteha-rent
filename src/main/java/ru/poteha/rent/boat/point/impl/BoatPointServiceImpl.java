package ru.poteha.rent.boat.point.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.point.BoatPointRepository;
import ru.poteha.rent.boat.point.BoatPointService;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint_;
import ru.poteha.rent.boat.point.model.BoatPointCreate;
import ru.poteha.rent.boat.point.model.BoatPointSearch;
import ru.poteha.rent.boat.point.model.BoatPointShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatPointServiceImpl implements BoatPointService {
    private final BoatPointRepository boatPointRepository;
    private final BoatPointMappers boatPointMapper;

    @Override
    @Transactional
    public BoatPointShort create(BoatPointCreate model, UUID ownerId) {
        var point = boatPointMapper.fromCreate(model, ownerId);
        return boatPointMapper.toShort(boatPointRepository.save(point));
    }

    @Override
    public Page<BoatPointShort> searchBy(BoatPointSearch search, UUID userId, Pageable page) {
        return boatPointRepository.findBy(Specification.allOf(
                (rt, cq, cb) -> cb.isTrue(rt.get(BoatPoint_.ENABLED))
        ), query -> query.page(page).map(boatPointMapper::toShort));
    }

    @Override
    public boolean isMyPoint(UUID pointId, UUID userId) {
        return boatPointRepository.existsByIdAndOwnerId(pointId, userId);
    }

}
