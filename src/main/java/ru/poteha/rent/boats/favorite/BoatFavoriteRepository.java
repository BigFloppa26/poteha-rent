package ru.poteha.rent.boats.favorite;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boats.favorite.impl.jpa.BoatFavorite;

import java.util.Optional;
import java.util.UUID;

public interface BoatFavoriteRepository extends JpaRepository<BoatFavorite, UUID> {
    Optional<BoatFavorite> findByBoatIdAndUserId(UUID boatId, UUID userId);

    void deleteByBoatIdAndUserId(UUID boatId, UUID userId);
}
