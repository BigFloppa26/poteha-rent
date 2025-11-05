package ru.poteha.rent.base.message;

import ru.poteha.rent.base.message.impl.jpa.BaseMessage;
import ru.poteha.rent.base.message.model.BaseMessageCreate;
import ru.poteha.rent.base.message.model.BaseMessageShort;

import java.util.UUID;

public interface BaseMessageMapper {
    BaseMessageShort toShort(BaseMessage message);

    BaseMessage fromCreate(BaseMessageCreate create, UUID baseId, UUID userId);
}
