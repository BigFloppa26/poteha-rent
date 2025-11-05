package ru.poteha.rent.base.message;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;

import java.util.UUID;

public interface BaseMessageRepository extends JpaRepository<BaseMessage, UUID> {
    Page<BaseMessage> findByBaseId(UUID baseId, Pageable pageable);
}
