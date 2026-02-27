package ru.poteha.rent.base.base;

import java.util.UUID;

public interface BaseCheck {
    boolean isMy(UUID ownerId, UUID baseId);
}
