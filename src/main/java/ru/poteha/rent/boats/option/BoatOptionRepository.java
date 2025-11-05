package ru.poteha.rent.boats.option;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;

import java.util.UUID;

public interface BoatOptionRepository extends JpaRepository<BoatOption, UUID> {
}
