package ru.poteha.rent.notification.port.rest;

import ru.poteha.rent.notification.impl.jpa.Notification;

import java.util.UUID;

public class NotificationTestDataFactory {

    public static Notification notification() {
        var notification = new Notification();
        notification.setId(UUID.randomUUID());
        notification.setRecipient("");
        return notification;
    }
}
