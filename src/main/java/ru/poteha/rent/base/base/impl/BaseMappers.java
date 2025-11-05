package ru.poteha.rent.base.base.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.BaseMapper;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BaseMappers implements BaseMapper {
    private final EntityManager em;

    @Override
    public Base fromCreate(BaseCreate model, UUID ownerId) {
        var target = new Base();
        target.setName(model.getName());
        target.setEnabled(model.isEnabled());
        target.setAddress(model.getAddress());
        target.setLatitude(model.getLatitude());
        target.setLongitude(model.getLongitude());
        target.setDescription(model.getDescription());
        target.setOwner(em.getReference(User.class, ownerId));
        target.setWorkHours(new WorkHours(
                model.getMonday(),
                model.getTuesday(),
                model.getWednesday(),
                model.getThursday(),
                model.getFriday(),
                model.getSaturday(),
                model.getSunday()
        ));
        return target;
    }

    @Override
    public BaseDetail toDetail(Base model) {
        var target = new BaseDetail();
        target.setId(model.getId());
        return target;
    }
}
