package ru.poteha.rent.boat.base.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.base.BoatBaseMapper;
import ru.poteha.rent.boat.base.impl.jpa.BoatBase;
import ru.poteha.rent.boat.base.model.BoatBaseCreate;
import ru.poteha.rent.boat.base.model.BoatBaseDetail;
import ru.poteha.rent.boat.base.impl.jpa.WorkHours;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BoatBaseMappers implements BoatBaseMapper {
    private final EntityManager em;

    @Override
    public BoatBaseDetail toDetail(BoatBase entity) {
        var target = new BoatBaseDetail();
        target.setId(entity.getId());
        return target;
    }

    BoatBase fromCreate(BoatBaseCreate create, UUID ownerId) {
        var target = new BoatBase();
        target.setEnabled(create.isEnabled());
        target.setAddress(create.getAddress());
        target.setLatitude(create.getLatitude());
        target.setLongitude(create.getLongitude());
        target.setDescription(create.getDescription());
        target.setOwner(em.getReference(User.class, ownerId));
        target.setWorkHours(new WorkHours(
                create.getMonday(),
                create.getTuesday(),
                create.getWednesday(),
                create.getThursday(),
                create.getFriday(),
                create.getSaturday(),
                create.getSunday()
        ));
        return target;
    }
}
