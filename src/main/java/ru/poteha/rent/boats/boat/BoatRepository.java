package ru.poteha.rent.boats.boat;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;

import java.util.UUID;

public interface BoatRepository extends JpaRepository<Boat, UUID> {
}
