package ru.poteha.rent.notification.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.notification.NotificationService;
import ru.poteha.rent.notification.model.NotificationType;

import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    @Override
    public void send(NotificationType type, String template, Map<String, Object> attributes) {

    }
}
