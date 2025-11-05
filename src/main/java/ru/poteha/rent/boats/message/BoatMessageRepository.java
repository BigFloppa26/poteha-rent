package ru.poteha.rent.boats.message;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.boats.message.impl.jpa.BoatMessage;

import java.util.UUID;

public interface BoatMessageRepository extends JpaRepository<BoatMessage, UUID> {
}
