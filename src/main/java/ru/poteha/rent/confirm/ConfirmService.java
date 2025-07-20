package ru.poteha.rent.confirm;

import org.springframework.security.core.Authentication;
import ru.poteha.rent.confirm.model.ConfirmCode;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmShort;

import java.util.UUID;
import java.util.function.Supplier;

public interface ConfirmService {
    <T> T getPayload(UUID id, Class<T> cls);

    ConfirmShort consume(ConfirmCode model);

    ConfirmShort consume(UUID id, String code);

    ConfirmShort generateAndSend(String feature, Supplier<ConfirmCreate> supplier);

    ConfirmShort generateAndSend(boolean feature, Supplier<ConfirmCreate> supplier);
}
