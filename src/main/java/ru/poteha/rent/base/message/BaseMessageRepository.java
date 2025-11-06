package ru.poteha.rent.base.message;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;

import java.util.Optional;
import java.util.UUID;

public interface BaseMessageRepository extends JpaRepository<BaseMessage, UUID> {
    Optional<BaseMessage> findByIdAndBaseId(UUID id, UUID baseId);

    Page<BaseMessage> findByBaseId(UUID baseId, Pageable pageable);
}
