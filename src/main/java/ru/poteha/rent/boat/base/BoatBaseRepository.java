package ru.poteha.rent.boat.base;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.boat.base.impl.jpa.BoatBase;

import java.util.UUID;

public interface BoatBaseRepository extends JpaRepository<BoatBase, UUID>, JpaSpecificationExecutor<BoatBase> {
}
