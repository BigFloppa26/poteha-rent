package ru.poteha.rent.boat.object.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.poteha.rent.boat.object.BoatObjectRepository;
import ru.poteha.rent.boat.object.BoatObjectService;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject_;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.boat.object.model.BoatObjectSearch;
import ru.poteha.rent.boat.object.model.BoatObjectShort;
import ru.poteha.rent.itemstatic.option.OptionRepository;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatObjectServiceImpl implements BoatObjectService {
    private final BoatObjectRepository boatObjectRepository;
    private final BoatObjectMappers boatObjectMapper;

    private final OptionRepository optionRepository;

    @Override
    @Transactional
    public void createObject(UUID userId, BoatObjectCreate model) {
        var object = boatObjectMapper.fromCreate(userId, model, optionRepository::findOptionById);
        boatObjectRepository.save(object);
    }

    @Override
    public Page<BoatObjectShort> searchBy(UUID userId, BoatObjectSearch search, Pageable page) {
        return boatObjectRepository.findBy(Specification.allOf(
                (r, cq, cb) -> StringUtils.hasText(search.getQ())
                        ? cb.like(r.get(BoatObject_.TITLE), "%" + search.getQ() + "%")
                        : null
        ), query -> query.page(page).map(it -> aggregate(it, userId)));
    }

    BoatObjectShort aggregate(BoatObject object, UUID userId) {
        return boatObjectMapper.toShort(userId, object, optionRepository::findOptionById);
    }
}
