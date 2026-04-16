package ru.poteha.rent.base.base;

import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.base.base.model.BaseShort;

import java.util.UUID;

public interface BaseMapper {
    Base fromCreate(BaseCreate model, UUID ownerId);

    BaseDetail toDetail(Base model);

    BaseShort toShort(Base model);
}
