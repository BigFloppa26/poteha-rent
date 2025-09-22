package ru.poteha.rent.reserved;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.reserved.impl.jpa.Reserve;

import java.util.UUID;

public interface ReserveRepository extends JpaRepository<Reserve, UUID> {
}
