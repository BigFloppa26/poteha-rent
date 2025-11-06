package ru.poteha.rent.base.base;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.base.base.impl.jpa.Base;

import java.util.UUID;

public interface BaseRepository extends JpaRepository<Base, UUID>, JpaSpecificationExecutor<Base> {
    boolean existsByIdAndOwnerId(UUID id, UUID ownerId);
}
