package ru.poteha.rent.base.message;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.base.message.model.BaseMessageCreate;
import ru.poteha.rent.base.message.model.BaseMessageShort;

import java.util.UUID;

public interface BaseMessageService {
    Page<BaseMessageShort> getByBaseId(UUID baseId, Pageable page);

    void replyMessage(UUID baseId, UUID messageId, UUID ownerId, BaseMessageCreate model);

    void sendMessage(UUID baseId, UUID userId, BaseMessageCreate model);
}
