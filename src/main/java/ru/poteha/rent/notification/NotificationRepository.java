package ru.poteha.rent.notification;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.notification.impl.jpa.Notification;

import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {
}
