package ru.poteha.rent.confirm.model;

import ru.poteha.rent.confirm.impl.jpa.Confirm;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public final class ConfirmFactory {

    public static Confirm supply(AtomicReference<Confirm> reference, Consumer<Confirm> consumer) {
        return reference.getAndUpdate(confirm -> {
            confirm.setId(UUID.randomUUID());
            consumer.accept(confirm);
            return confirm;
        });
    }

    public static Confirm supply(AtomicReference<Confirm> reference, Confirm initConfirm, Consumer<Confirm> consumer) {
        reference.set(initConfirm);
        return supply(reference, consumer);
    }

}
