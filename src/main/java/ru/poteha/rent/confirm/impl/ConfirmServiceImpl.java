package ru.poteha.rent.confirm.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.poteha.rent.confirm.ConfirmRepository;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCode;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.itemstatic.feature.FeatureRepository;
import ru.poteha.rent.notification.NotificationService;
import ru.poteha.rent.notification.model.NotificationCreate;


import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.function.Supplier;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConfirmServiceImpl implements ConfirmService {
    private final NotificationService notificationService;
    private final FeatureRepository featureRepository;
    private final ConfirmRepository confirmRepository;
    private final ConfirmMappers confirmMapper;
    private final ObjectMapper objectMapper;

    @Value("${spring.confirm.expires}")
    protected Duration expires;
    @Value("${spring.confirm.attempts}")
    protected int attempts;

    @Override
    public <T> T getPayload(UUID id, Class<T> cls) {
        var confirm = confirmRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        if (!confirm.isConfirmed())
            throw new EntityNotFoundException("Confirm does not exist");
        var payload = objectMapper.convertValue(confirm.getPayload(), cls);
        confirmRepository.delete(confirm);
        return payload;
    }

    @Override
    public ConfirmShort resend(UUID id) {
        var confirm = confirmRepository.findById(id).orElseThrow(EntityNotFoundException::new);

        var confirmCreate = new ConfirmCreate(confirm.getUrl(), confirm.getPayload());
        if (confirm.getAttempts() > 0) {
            confirm.getNotification().setModified(LocalDateTime.now());
            confirm.setAttempts(attempts);
            confirmCreate.setNotification(NotificationCreate.builder()
                    .type(confirm.getNotification().getType())
                    .recipient(confirm.getNotification().getRecipient())
                    .header(confirm.getNotification().getHeader())
                    .template("pwdChange.ftl")
                    .build());
            confirmRepository.save(confirm);
        }
        return generateAndSend(true, confirmCreate);
    }

    @Override
    public ConfirmShort consume(ConfirmCode model) {
        return consume(model.getId(), model.getCode());
    }

    @Override
    public ConfirmShort consume(UUID id, String code) {
        var confirm = confirmRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        if (confirm.getModified().plus(expires).isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Confirm expired");
        }
        if (!confirm.getCode().equals(code)) {
            if (confirm.getAttempts() <= 0) {
                throw new RuntimeException("Attempt count exceeded");
            }
            confirm.setAttempts((confirm.getAttempts() - 1));
            confirmRepository.save(confirm);
            throw new RuntimeException("Illegal confirm code");
        } else {
            confirm.setConfirmed(true);
        }
        return confirmMapper.toShort(confirmRepository.save(confirm));
    }

    @Override
    public ConfirmShort generateAndSend(String feature, Supplier<ConfirmCreate> supplier) {
        return generateAndSend(featureRepository.isEnabled(feature), supplier);
    }

    @Override
    public ConfirmShort generateAndSend(boolean feature, Supplier<ConfirmCreate> supplier) {
        return generateAndSend(feature, supplier.get());
    }

    ConfirmShort generateAndSend(boolean feature, ConfirmCreate model) {
        var confirm = confirmMapper.fromCreate(model, !feature);
        confirm.setPayload(objectMapper.convertValue(model.getPayload(), JsonNode.class));
        confirm.setAttempts(attempts);
        confirm.setCode("11111");

        confirmRepository.saveAndFlush(confirm);
        if (feature) {
            confirmMapper.enrichNotification(model.getNotification(), confirm);
            notificationService.sendAsync(model.getNotification(), uuid -> {
                log.debug("Отправлено уведомление {} для подтверждения {}", uuid, confirm.getId());
                confirmRepository.updateNotificationByConfirm(uuid, confirm.getId());
            });
        }

        return confirmMapper.toShort(confirm);
    }
}
