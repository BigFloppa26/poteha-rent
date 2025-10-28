package ru.poteha.rent.boat.option;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;

import java.util.List;
import java.util.UUID;

public interface BoatOptionRepository extends JpaRepository<BoatOption, UUID> {
    List<BoatOption> findByBoatId(UUID boatId);
}
