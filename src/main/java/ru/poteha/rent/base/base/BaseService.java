package ru.poteha.rent.base.base;

import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.base.base.model.BaseSearch;
import ru.poteha.rent.base.base.model.BaseShort;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

public interface BaseService {
    BaseDetail createBase(BaseCreate model, UUID ownerId);

    List<BaseShort> findBasesBySearch(BaseSearch search);

    BaseDetail searchBaseById(UUID baseId, List<Role> roles);
}
