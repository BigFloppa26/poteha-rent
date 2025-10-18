package ru.poteha.rent.boat.point.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.point.BoatPointMapper;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;
import ru.poteha.rent.boat.point.impl.jpa.WorkHours;
import ru.poteha.rent.boat.point.model.BoatPointCreate;
import ru.poteha.rent.boat.point.model.BoatPointShort;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class BoatPointMappers implements BoatPointMapper {
    private final EntityManager em;

    @Override
    public BoatPointShort toShort(BoatPoint point) {
        var target = new BoatPointShort();
        target.setId(point.getId());
        target.setName(point.getName());
        target.setEnabled(point.isEnabled());
        target.setDescription(point.getDescription());
        target.setMonday(point.getWorkHours().getMonday());
        target.setTuesday(point.getWorkHours().getTuesday());
        target.setWednesday(point.getWorkHours().getWednesday());
        target.setFriday(point.getWorkHours().getFriday());
        target.setSaturday(point.getWorkHours().getSaturday());
        target.setSunday(point.getWorkHours().getSunday());
        return target;
    }

    public BoatPoint fromCreate(BoatPointCreate model, UUID ownerId) {
        var point = new BoatPoint();
        point.setEnabled(true);
        point.setName(model.getName());
        point.setDescription(model.getDescription());
        point.setWorkHours(fromCreate(model));
        point.setOwner(em.getReference(User.class, ownerId));
        return point;
    }

    private WorkHours fromCreate(BoatPointCreate model) {
        var workHours = new WorkHours();
        workHours.setMonday(model.getMonday());
        workHours.setTuesday(model.getTuesday());
        workHours.setWednesday(model.getWednesday());
        workHours.setThursday(model.getThursday());
        workHours.setFriday(model.getFriday());
        workHours.setSaturday(model.getSaturday());
        workHours.setSunday(model.getSunday());
        return workHours;
    }
}
