package ru.poteha.rent.confirm.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.confirm.ConfirmMapper;
import ru.poteha.rent.confirm.impl.jpa.Confirm;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.notification.impl.jpa.Notification;
import ru.poteha.rent.notification.model.NotificationCreate;

import java.util.HashMap;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
class ConfirmMappers implements ConfirmMapper {
    private final EntityManager em;

    @Override
    public ConfirmShort toShort(Confirm confirm) {
        var confirmShort = new ConfirmShort();
        confirmShort.setConfirmed(confirm.isConfirmed());
        confirmShort.setUrl(confirm.getUrl());
        confirmShort.setId(confirm.getId());
        return confirmShort;
    }

    public Confirm fromCreate(ConfirmCreate model, boolean confirmed) {
        var confirm = new Confirm();
        confirm.setConfirmed(confirmed);
        confirm.setUrl(model.getUrl());
        return confirm;
    }

    void setNotification(Confirm confirm, UUID notificationId) {
        confirm.setNotification(em.getReference(Notification.class, notificationId));
    }

    void enrichNotification(NotificationCreate notificationCreate, Confirm confirm) {
        if (notificationCreate.getAttributes() == null) {
            notificationCreate.setAttributes(new HashMap<>());
        }
        notificationCreate.getAttributes().put("confirmCode", confirm.getCode());
    }

}
