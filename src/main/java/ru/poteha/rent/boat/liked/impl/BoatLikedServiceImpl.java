package ru.poteha.rent.boat.liked.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.liked.BoatLikedMapper;
import ru.poteha.rent.boat.liked.BoatLikedRepository;
import ru.poteha.rent.boat.liked.BoatLikedService;
import ru.poteha.rent.boat.liked.impl.jpa.BoatLiked;
import ru.poteha.rent.boat.liked.impl.jpa.BoatLiked_;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatLikedServiceImpl implements BoatLikedService {
    private final BoatLikedRepository boatLikedRepository;
    private final BoatLikedMappers boatLikedMapper;

    @Override
    @Transactional
    public void putBoatLike(UUID userId, UUID boatId) {
        var boatLiked = boatLikedRepository.findByUserIdAndBoatId(userId, boatId).orElseGet(BoatLiked::new);
        boatLikedMapper.updateBoat(boatLiked, userId, boatId);
        boatLikedRepository.save(boatLiked);
    }

    @Override
    @Transactional
    public void putBaseLike(UUID userId, UUID baseId) {
        var boatLiked = boatLikedRepository.findByUserIdAndBaseId(userId, baseId).orElseGet(BoatLiked::new);
        boatLikedMapper.updateBase(boatLiked, userId, baseId);
        boatLikedRepository.save(boatLiked);
    }

    @Override
    public void removeBoatLike(UUID userId, UUID boatId) {
        boatLikedRepository.delete((rt, cq, cb) -> cb.and(
                cb.equal(rt.get(BoatLiked_.BOAT), boatId),
                cb.equal(rt.get(BoatLiked_.USER), userId)
        ));
    }

    @Override
    public void removeBaseLike(UUID userId, UUID baseId) {
        boatLikedRepository.delete((rt, cq, cb) -> cb.and(
                cb.equal(rt.get(BoatLiked_.BASE), baseId),
                cb.equal(rt.get(BoatLiked_.USER), userId)
        ));
    }
}
