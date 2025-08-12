package ru.poteha.rent.notification.port.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.poteha.rent.notification.impl.jpa.Notification;
import ru.poteha.rent.notification.model.NotificationCreate;
import ru.poteha.rent.notification.model.NotificationType;

import java.util.HashMap;
import java.util.UUID;

public class NotificationTestDataFactory {

    public static Notification notification() {
        var notification = new Notification();
        notification.setId(UUID.randomUUID());
        notification.setRecipient("Test");
        return notification;
    }

    public static byte[] notificationCreate() throws JsonProcessingException {
        var notificationCreate = NotificationCreate.builder()
                .type(NotificationType.EMAIL)
                .attributes(new HashMap<>())
                .recipient("Test")
                .template("Test")
                .header("Test")
                .build();
        return new ObjectMapper().writeValueAsBytes(notificationCreate);
    }
}