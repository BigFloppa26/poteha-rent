package ru.poteha.rent.notification;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.notification.model.*;

import java.util.UUID;

public interface NotificationService {
    Page<NotificationShort> searchBy(NotificationSearch search, Pageable page);

    NotificationDetail getDetailById(UUID id);

    NotificationShort send(NotificationCreate model);
}
