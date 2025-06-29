package ru.poteha.rent.notification.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class NotificationShort {
    private UUID id;
    private String header;
    private String recipient;
    private NotificationType type;
    private NotificationStatus status;
}
