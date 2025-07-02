package ru.poteha.rent.confirm.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.confirm.ConfirmMapper;
import ru.poteha.rent.confirm.impl.jpa.Confirm;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.notification.NotificationMapper;
import ru.poteha.rent.notification.impl.jpa.Notification;
import ru.poteha.rent.notification.model.NotificationCreate;
import ru.poteha.rent.notification.model.NotificationShort;

import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Slf4j
@Service
@RequiredArgsConstructor
class ConfirmMappers implements ConfirmMapper {
    private final EntityManager em;

    @Override
    public ConfirmShort toShort(Confirm confirm) {
        return null;
    }

    public Confirm fromCreate(ConfirmCreate model, String code) {
        var confirm = new Confirm();
        confirm.setAttributes(model.getAttributes());
        confirm.setExtId(model.getExtId());
        confirm.setUrl(model.getUrl());
        confirm.setCode(code);
        return confirm;
    }

    ConfirmShort toShort(Confirm confirm, boolean enabled) {
        var target = new ConfirmShort();
        target.setId(confirm.getId());
        target.setConfirmed(enabled);

        return null;
    }

    void setNotification(Confirm confirm, UUID notificationId) {
        confirm.setNotification(em.getReference(Notification.class, notificationId));
    }

    NotificationCreate toNotification(ConfirmCreate model, String code) {
        model.getAttributes().put("code", code);

        var notification = new NotificationCreate();
        notification.setAttributes(model.getAttributes());
        notification.setRecipient(model.getRecipient());
        notification.setTemplate(model.getTemplate());
        notification.setAttributes(model.getAttributes());
        notification.setType(model.getType());
        notification.setHeader(model.getHeader());

        return notification;
    }

}
