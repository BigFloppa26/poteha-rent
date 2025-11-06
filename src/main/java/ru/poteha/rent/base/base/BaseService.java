package ru.poteha.rent.base.base;

import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;

import java.util.UUID;

public interface BaseService {
    BaseDetail createBase(BaseCreate model, UUID ownerId);

    boolean isMyBase(UUID ownerId, UUID baseId);
}
