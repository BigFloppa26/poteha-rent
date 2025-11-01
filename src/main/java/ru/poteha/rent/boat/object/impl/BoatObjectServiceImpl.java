package ru.poteha.rent.boat.object.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.object.BoatObjectRepository;
import ru.poteha.rent.boat.object.BoatObjectService;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject_;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.boat.object.model.BoatObjectSearch;
import ru.poteha.rent.boat.object.model.BoatObjectShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatObjectServiceImpl implements BoatObjectService {
    private final BoatObjectRepository boatObjectRepository;
    private final BoatObjectMappers boatObjectMapper;

    @Override
    @Transactional
    public void createObject(UUID userId, BoatObjectCreate model) {
        var object = boatObjectMapper.fromCreate(model);
        boatObjectRepository.save(object);
    }

    @Override
    public Page<BoatObjectShort> searchBy(UUID userId, BoatObjectSearch search, Pageable page) {
        return boatObjectRepository.findBy(Specification.allOf(
                (rt, cq, cb) -> search.getBase() != null
                        ? cb.equal(rt.get(BoatObject_.BASE), search.getBase())
                        : null
        ), query -> query.page(page).map(it -> aggregate(it, userId)));
    }

    BoatObjectShort aggregate(BoatObject object, UUID userId) {
        return boatObjectMapper.toShort(userId, object, null);
    }
}
