package ru.poteha.rent.boat.liked.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.base.impl.jpa.BoatBase;
import ru.poteha.rent.boat.liked.BoatLikedMapper;
import ru.poteha.rent.boat.liked.impl.jpa.BoatLiked;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BoatLikedMappers implements BoatLikedMapper {
    private final EntityManager em;

    void updateBoat(BoatLiked liked, UUID userId, UUID boatId) {
        liked.setBoat(em.getReference(BoatObject.class, boatId));
        liked.setUser(em.getReference(User.class, userId));
    }

    void updateBase(BoatLiked liked, UUID userId, UUID baseId) {
        liked.setBase(em.getReference(BoatBase.class, baseId));
        liked.setUser(em.getReference(User.class, userId));
    }
}
