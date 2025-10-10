package ru.poteha.rent.notification.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.poteha.rent.notification.NotificationRepository;
import ru.poteha.rent.notification.impl.jpa.Notification_;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationSchedulers {

    private final NotificationRepository notificationRepository;

    @Scheduled(cron = "0 0 0 1 1/3 *")
    public void cleanup() {
        notificationRepository.delete((root, query, builder) -> {
            log.debug("Удаление писем старше 3-ёх месяцев");
            return builder.lessThan(root.get(Notification_.CREATED), LocalDateTime.now().minusMonths(3));
        });
    }

}
