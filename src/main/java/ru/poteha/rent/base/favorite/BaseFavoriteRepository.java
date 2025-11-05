package ru.poteha.rent.base.favorite;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;

import java.util.Optional;
import java.util.UUID;

public interface BaseFavoriteRepository extends JpaRepository<BaseFavorite, UUID> {
    Optional<BaseFavorite> findByUserIdAndBaseId(UUID userId, UUID baseId);

    void deleteByUserIdAndBaseId(UUID userId, UUID baseId);
}
