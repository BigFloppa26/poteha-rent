package ru.poteha.rent.boat.point;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;

import java.util.UUID;

public interface BoatPointRepository extends JpaRepository<BoatPoint, UUID>, JpaSpecificationExecutor<BoatPoint> {
    boolean existsByIdAndOwnerId(UUID id, UUID ownerId);
}
