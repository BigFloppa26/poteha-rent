package ru.poteha.rent.confirm;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.confirm.impl.jpa.Confirm;

import java.util.UUID;

public interface ConfirmRepository extends JpaRepository<Confirm, UUID> {
}
