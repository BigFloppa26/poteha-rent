package ru.poteha.rent.reserved.message;

import ru.poteha.rent.reserved.message.impl.jpa.ReserveMessage;
import ru.poteha.rent.reserved.message.model.ReserveMessageCreate;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort;

import java.util.UUID;

public interface ReserveMessageMapper {
    ReserveMessageShort toShort(ReserveMessage message, UUID userId);

    ReserveMessage fromCreate(ReserveMessageCreate create, UUID reserveId, UUID userId);
}
