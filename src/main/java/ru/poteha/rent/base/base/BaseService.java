package ru.poteha.rent.base.base;

import ru.poteha.rent.base.base.model.*;
import ru.poteha.rent.base.base.model.BaseModify.BaseUpdate;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

public interface BaseService {
    BaseDetail createBase(BaseCreate model, UUID ownerId);

    List<BaseShort> findBasesBySearch(BaseSearch search);

    BaseDetail searchBaseById(UUID baseId, List<Role> roles);

    void updateBase(UUID baseId, BaseUpdate request);
}
