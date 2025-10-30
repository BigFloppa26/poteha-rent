package ru.poteha.rent.boat.object;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface BoatObjectRepository extends JpaRepository<BoatObject, UUID>, JpaSpecificationExecutor<BoatObject> {
    @EntityGraph(attributePaths = {"options", "point"})
    List<BoatObject> findByIdIn(Collection<UUID> ids);
}
