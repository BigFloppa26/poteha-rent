package ru.poteha.rent.boat.object.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.object.BoatObjectRepository;
import ru.poteha.rent.boat.object.BoatObjectService;
import ru.poteha.rent.boat.object.model.BoatObjectCreate;
import ru.poteha.rent.itemstatic.option.OptionRepository;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatObjectServiceImpl implements BoatObjectService {
    private final BoatObjectRepository objectRepository;
    private final BoatObjectMappers boatObjectMapper;

    private final OptionRepository optionRepository;

    @Override
    @Transactional
    public void createObject(UUID userId, BoatObjectCreate model) {
        var object = boatObjectMapper.fromCreate(userId, model, optionRepository::findOptionById);
        objectRepository.save(object);
    }
}
