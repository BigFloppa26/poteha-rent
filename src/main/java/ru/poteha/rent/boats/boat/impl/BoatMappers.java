package ru.poteha.rent.boats.boat.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.boats.boat.BoatMapper;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.boat.model.BoatCreate;
import ru.poteha.rent.boats.boat.model.BoatDetail;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;

import java.util.ArrayList;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatMappers implements BoatMapper {
    private final EntityManager em;

    @Override
    public BoatDetail toDetail(Boat boat) {
        return null;
    }

    @Override
    public Boat fromCreate(BoatCreate create, UUID ownerId) {
        var target = new Boat();
        target.setBase(em.getReference(Base.class, create.getBaseId()));
        target.setWeekdayPricePerHour(create.getWeekdayPricePerHour());
        target.setWeekendPricePerHour(create.getWeekendPricePerHour());
        target.setWeekdayPricePerDay(create.getWeekdayPricePerDay());
        target.setWeekendPricePerDay(create.getWeekendPricePerDay());
        target.setDescription(create.getDescription());
        target.setEnabled(create.isEnabled());
        target.setName(create.getName());
        var options = new ArrayList<BoatOption>();
        if (create.getOptions() != null) for (var option : create.getOptions()) {
            options.add(this.fromOptionCreate(option));
        }
        target.setOptions(options);
        return target;
    }

    private BoatOption fromOptionCreate(BoatCreate.BoatOptionCreate create) {
        var target = new BoatOption();
        target.setName(create.getName());
        target.setEnabled(create.isEnabled());
        target.setDescription(create.getDescription());
        target.setWeekdayFixPrice(create.getWeekdayFixPrice());
        target.setWeekendFixPrice(create.getWeekendFixPrice());
        target.setWeekdayPricePerDay(create.getWeekdayPricePerDay());
        target.setWeekendPricePerDay(create.getWeekendPricePerDay());
        target.setWeekdayPricePerHour(create.getWeekdayPricePerHour());
        target.setWeekendPricePerHour(create.getWeekendPricePerHour());
        return target;
    }
}
