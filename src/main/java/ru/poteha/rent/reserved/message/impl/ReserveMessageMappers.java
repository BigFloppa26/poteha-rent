package ru.poteha.rent.reserved.message.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.reserved.message.ReserveMessageMapper;
import ru.poteha.rent.reserved.message.impl.jpa.ReserveMessage;
import ru.poteha.rent.reserved.message.model.ReserveMessageCreate;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort.*;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReserveMessageMappers implements ReserveMessageMapper {
    private final EntityManager em;

    @Override
    public ReserveMessageShort toShort(ReserveMessage message, UUID userId) {
        var target = new ReserveMessageShort();
        target.setId(message.getId());
        target.setMessage(message.getMessage());
        target.setCreated(message.getCreated());
        target.setAttachments(message.getAttachments());
        target.setUser(new ReserveMessageUserShort(
                message.getUser().getId(),
                message.getUser().getId() == userId,
                message.getUser().getFirstName()
        ));
        return target;
    }

    @Override
    public ReserveMessage fromCreate(ReserveMessageCreate create, UUID reserveId, UUID userId) {
        var target = new ReserveMessage();
        target.setMessage(create.getMessage());
        target.setReserve(em.getReference(Reserve.class, reserveId));
        target.setUser(em.getReference(User.class, userId));
        return target;
    }
}
