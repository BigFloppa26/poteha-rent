package ru.poteha.rent.user.model;

import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;

public final class UserFactory {

    public static User supply(Consumer<User> consumer) {
        var user = new User();
        user.setPassword("{noop}password!2");
        user.setId(UUID.randomUUID());
        user.setEnabled(true);
        consumer.accept(user);
        return user;
    }

    public static User supply(AtomicReference<User> atomicReference, Consumer<User> consumer) {
        return atomicReference.getAndUpdate(user -> {
            user.setPassword("{noop}password!2");
            user.setId(UUID.randomUUID());
            user.setEnabled(true);
            consumer.accept(user);
            return user;
        });
    }

}
