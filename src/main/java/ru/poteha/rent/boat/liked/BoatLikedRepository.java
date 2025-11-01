package ru.poteha.rent.boat.liked;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.boat.liked.impl.jpa.BoatLiked;

import java.util.Optional;
import java.util.UUID;

public interface BoatLikedRepository extends JpaRepository<BoatLiked, UUID>, JpaSpecificationExecutor<BoatLiked> {
    Optional<BoatLiked> findByUserIdAndBoatId(UUID userId, UUID boatId);

    Optional<BoatLiked> findByUserIdAndBaseId(UUID userId, UUID baseId);
}
