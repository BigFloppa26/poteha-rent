package ru.poteha.rent.notification;

import ru.poteha.rent.notification.model.NotificationType;

import java.util.Map;

public interface NotificationService {
    void send(NotificationType type, String template, Map<String, Object> attributes);
}
