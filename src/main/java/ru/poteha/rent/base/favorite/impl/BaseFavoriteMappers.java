package ru.poteha.rent.base.favorite.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.favorite.BaseFavoriteMapper;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BaseFavoriteMappers implements BaseFavoriteMapper {
    private final EntityManager em;

    void update(BaseFavorite baseFavorite, UUID userId, UUID baseId) {
        baseFavorite.setBase(em.getReference(Base.class, baseId));
        baseFavorite.setUser(em.getReference(User.class, userId));
    }
}
