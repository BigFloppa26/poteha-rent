package ru.poteha.rent.boat.object.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.object.BoatObjectMapper;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.object.impl.jpa.BoatOption;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.boat.object.model.BoatObjectCreate.BoatObjectOption;
import ru.poteha.rent.boat.object.model.BoatObjectShort;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;
import ru.poteha.rent.user.impl.jpa.User;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

@Slf4j
@Component
@RequiredArgsConstructor
class BoatObjectMappers implements BoatObjectMapper {
    private final EntityManager em;

    BoatObject fromCreate(UUID userId,
                          BoatObjectCreate model,
                          Function<UUID, Optional<Option>> optionMapper) {
        var target = new BoatObject();
        target.setTitle(model.getTitle());
        target.setDescription(model.getDescription());
        target.setOwner(em.getReference(User.class, userId));

        var options = new ArrayList<BoatOption>();
        model.getOptions().forEach(it -> optionMapper.apply(it.getId()).ifPresent(option -> options.add(mapBoatOption(it, option))));
        target.setOptions(options);

        return target;
    }

    BoatObjectShort toShort(UUID userId,
                            BoatObject object,
                            Function<UUID, Optional<Option>> optionMapper) {
        var target = new BoatObjectShort();
        target.setId(object.getId());
        target.setTitle(object.getTitle());
        target.setDescription(object.getDescription());
        return target;
    }

    private BoatOption mapBoatOption(BoatObjectOption model, Option option) {
        var target = new BoatOption();
        target.setOption(option);
        return target;
    }

}
