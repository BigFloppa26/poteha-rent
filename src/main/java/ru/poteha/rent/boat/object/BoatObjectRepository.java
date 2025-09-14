package ru.poteha.rent.boat.object;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;

import java.util.Optional;
import java.util.UUID;

public interface BoatObjectRepository extends JpaRepository<BoatObject, UUID> {
    Page<BoatObject> findByOwnerId(UUID ownerId, Pageable pageable);

    @Cacheable(cacheNames = "boat:object:id", key = "#id")
    Optional<BoatObject> findDistinctById(@NonNull UUID id);
}
