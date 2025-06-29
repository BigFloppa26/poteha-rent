package ru.poteha.rent.notification.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.notification.NotificationMapper;
import ru.poteha.rent.notification.impl.jpa.Notification;
import ru.poteha.rent.notification.model.NotificationShort;

@Slf4j
@Component
@RequiredArgsConstructor
class NotificationMappers implements NotificationMapper {
    @Override
    public NotificationShort toShort(Notification notification) {
        var target = new NotificationShort();
        target.setId(notification.getId());
        target.setType(notification.getType());
        target.setHeader(notification.getHeader());
        target.setStatus(notification.getStatus());
        target.setRecipient(notification.getRecipient());
        return target;
    }
}
