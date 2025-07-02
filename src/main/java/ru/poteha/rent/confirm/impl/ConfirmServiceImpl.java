package ru.poteha.rent.confirm.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.confirm.ConfirmRepository;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCode;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.itemstatic.feature.FeatureRepository;
import ru.poteha.rent.notification.NotificationService;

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

    @Override
    public ConfirmShort consume(ConfirmCode model) {
        return consume(model.getId(), model.getCode());
    }

    @Override
    public ConfirmShort consume(UUID id, String code) {
        var confirm = confirmRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        confirm.setConfirmed(false);
        return confirmMapper.toShort(confirm);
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
        var code = "1111";
        var confirm = confirmMapper.fromCreate(model, code);
        if (feature) {
            var notification = notificationService.send(confirmMapper.toNotification(model, code));
            confirmMapper.setNotification(confirm, notification.getId());
        }
        return confirmMapper.toShort(confirmRepository.save(confirm), feature);
    }


}
