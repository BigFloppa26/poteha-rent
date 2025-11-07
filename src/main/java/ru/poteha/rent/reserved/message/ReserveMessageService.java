package ru.poteha.rent.reserved.message;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.reserved.message.model.ReserveMessageCreate;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort;

import java.util.UUID;

public interface ReserveMessageService {
    void sendMessage(UUID reserveId, UUID userId, ReserveMessageCreate create);

    Page<ReserveMessageShort> getByReserve(UUID reserveId, UUID userId, Pageable pageable);
}
