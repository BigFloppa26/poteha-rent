package ru.poteha.rent.base.base.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.geolatte.geom.*;
import org.geolatte.geom.crs.CoordinateReferenceSystems;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.BaseMapper;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.base.base.model.BaseShort;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.Collections;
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

        target.setPoint(new Point<>(Positions.mkPosition(G2D.class, model.getLongitude(), model.getLatitude()),
                CoordinateReferenceSystems.WGS84));

        target.setDescription(model.getDescription());
        target.setOwner(em.getReference(User.class, ownerId));

        target.setMonday(new WorkHours(model.getMonday().getStartTime(), model.getMonday().getEndTime()));
        target.setTuesday(new WorkHours(model.getTuesday().getStartTime(), model.getTuesday().getEndTime()));
        target.setWednesday(new WorkHours(model.getWednesday().getStartTime(), model.getWednesday().getEndTime()));
        target.setThursday(new WorkHours(model.getThursday().getStartTime(), model.getThursday().getEndTime()));
        target.setFriday(new WorkHours(model.getFriday().getStartTime(), model.getFriday().getEndTime()));
        target.setSaturday(new WorkHours(model.getSaturday().getStartTime(), model.getSaturday().getEndTime()));
        target.setSunday(new WorkHours(model.getSunday().getStartTime(), model.getSunday().getEndTime()));

        return target;
    }

    @Override
    public BaseDetail toDetail(Base model) {
        var target = new BaseDetail();

        target.setFavorites(model.getFavorites() != null ? model.getFavorites() : Collections.emptySet());
        target.setMessages(model.getMessages() != null ? model.getMessages() : Collections.emptySet());
        target.setPhotos(model.getPhotos() != null ? model.getPhotos() : Collections.emptyList());
        target.setPhoneNumber(model.getPhoneNumber() != null ? model.getPhoneNumber() : null);

        target.setId(model.getId());
        target.setCreated(model.getCreated());
        target.setDescription(model.getDescription());
        target.setAddress(model.getAddress());
        target.setName(model.getName());

        target.setMonday(model.getMonday());
        target.setTuesday(model.getTuesday());
        target.setWednesday(model.getWednesday());
        target.setThursday(model.getThursday());
        target.setFriday(model.getFriday());
        target.setSaturday(model.getSaturday());
        target.setSunday(model.getSunday());
        target.setOwnerId(model.getOwner().getId());
        target.setPoint(new org.springframework.data.geo.Point(
                    model.getPoint().getPosition().getLon(),
                    model.getPoint().getPosition().getLat()
            ));
        return target;
    }

    @Override
    public BaseShort toShort(Base model) {
        var target = new BaseShort();
        target.setId(model.getId());
        target.setLatitude(model.getPoint().getPosition().getLat());
        target.setLongitude(model.getPoint().getPosition().getLon());
        return target;
    }
}
