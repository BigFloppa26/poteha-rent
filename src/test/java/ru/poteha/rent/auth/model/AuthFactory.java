package ru.poteha.rent.auth.model;

import ru.poteha.rent.auth.impl.jpa.Auth;

import java.util.function.Consumer;

public final class AuthFactory {

    public static Auth supply(Consumer<Auth> consumer) {
        var auth = new Auth();
        consumer.accept(auth);
        return auth;
    }

}
