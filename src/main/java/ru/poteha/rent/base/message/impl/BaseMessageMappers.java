package ru.poteha.rent.base.message.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.message.BaseMessageMapper;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;
import ru.poteha.rent.base.message.model.BaseMessageCreate;
import ru.poteha.rent.base.message.model.BaseMessageShort;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BaseMessageMappers implements BaseMessageMapper {
    private final EntityManager em;

    @Override
    public BaseMessageShort toShort(BaseMessage message) {
        var target = new BaseMessageShort();
        target.setId(message.getId());
        target.setCreated(message.getCreated());
        target.setMessage(message.getMessage());
        target.setBaseId(message.getBase().getId());
        target.setReply(new BaseMessageShort.BaseMessageReply(
                message.getReply().getCreated(),
                message.getReply().getMessage()
        ));
        target.setUser(new BaseMessageShort.BaseMessageUser(
                message.getUser().getFirstName(),
                message.getUser().getId()
        ));
        return target;
    }

    @Override
    public BaseMessage fromCreate(BaseMessageCreate create, UUID baseId, UUID userId) {
        var target = new BaseMessage();
        target.setHidden(create.isHidden());
        target.setMessage(create.getMessage());
        target.setBase(em.getReference(Base.class, baseId));
        target.setUser(em.getReference(User.class, userId));
        return target;
    }

    void setReply(BaseMessage message, BaseMessageCreate create, UUID baseId, UUID userId) {
        message.setReply(this.fromCreate(create, baseId, userId));
    }
}
