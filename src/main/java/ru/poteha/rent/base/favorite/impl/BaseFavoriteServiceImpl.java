package ru.poteha.rent.base.favorite.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.favorite.BaseFavoriteMapper;
import ru.poteha.rent.base.favorite.BaseFavoriteRepository;
import ru.poteha.rent.base.favorite.BaseFavoriteService;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BaseFavoriteServiceImpl implements BaseFavoriteService {
    private final BaseFavoriteRepository baseFavoriteRepository;
    private final BaseFavoriteMappers baseFavoriteMapper;

    @Async
    @Override
    @Transactional
    public void removeBaseFavorite(UUID userId, UUID baseId) {
        var baseFavorite = baseFavoriteRepository.findByUserIdAndBaseId(userId, baseId).orElseGet(BaseFavorite::new);
        baseFavoriteMapper.update(baseFavorite, userId, baseId);
        baseFavoriteRepository.save(baseFavorite);
    }

    @Async
    @Override
    public void addBaseFavorite(UUID userId, UUID baseId) {
        baseFavoriteRepository.deleteByUserIdAndBaseId(userId, baseId);
    }
}
