package ru.poteha.rent.boats.favorite.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.favorite.BoatFavoriteMapper;
import ru.poteha.rent.boats.favorite.impl.jpa.BoatFavorite;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BoatFavoriteMappers implements BoatFavoriteMapper {
    private final EntityManager em;

    void update(BoatFavorite favorite, UUID boatId, UUID userId) {
        favorite.setBoat(em.getReference(Boat.class, boatId));
        favorite.setUser(em.getReference(User.class, userId));
    }
}
