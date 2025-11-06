package ru.poteha.rent.reserved.message;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.reserved.message.impl.jpa.ReserveMessage;

import java.util.UUID;

public interface ReserveMessageRepository extends JpaRepository<ReserveMessage, UUID> {
    Page<ReserveMessage> findByReserveId(UUID reserveId, Pageable pageable);
}
