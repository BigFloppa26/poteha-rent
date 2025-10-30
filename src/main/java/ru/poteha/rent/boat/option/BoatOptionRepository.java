package ru.poteha.rent.boat.option;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;

import java.util.List;
import java.util.UUID;

public interface BoatOptionRepository extends JpaRepository<BoatOption, UUID>, JpaSpecificationExecutor<BoatOption> {
    List<BoatOption> findByBoatId(UUID boatId);
}
