package ru.poteha.rent.boats.favorite.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boats.favorite.BoatFavoriteRepository;
import ru.poteha.rent.boats.favorite.BoatFavoriteService;
import ru.poteha.rent.boats.favorite.impl.jpa.BoatFavorite;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatFavoriteServiceImpl implements BoatFavoriteService {
    private final BoatFavoriteRepository boatFavoriteRepository;
    private final BoatFavoriteMappers boatFavoriteMapper;

    @Async
    @Override
    public void removeBoatFavorite(UUID boatId, UUID userId) {
        boatFavoriteRepository.deleteByBoatIdAndUserId(boatId, userId);
    }

    @Async
    @Override
    @Transactional
    public void addBoatFavorite(UUID boatId, UUID userId) {
        var boatFavorite = boatFavoriteRepository.findByBoatIdAndUserId(boatId, userId).orElseGet(BoatFavorite::new);
        boatFavoriteMapper.update(boatFavorite, boatId, userId);
        boatFavoriteRepository.save(boatFavorite);
    }
}
