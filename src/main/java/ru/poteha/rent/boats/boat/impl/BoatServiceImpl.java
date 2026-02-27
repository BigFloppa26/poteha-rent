package ru.poteha.rent.boats.boat.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.base.BaseCheck;
import ru.poteha.rent.boats.boat.BoatRepository;
import ru.poteha.rent.boats.boat.BoatService;
import ru.poteha.rent.boats.boat.model.BoatCreate;
import ru.poteha.rent.boats.boat.model.BoatDetail;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatServiceImpl implements BoatService {
    private final BoatRepository boatRepository;
    private final BoatMappers boatMapper;
    private final BaseCheck baseCheck;

    @Override
    @Transactional
    public BoatDetail createBoat(BoatCreate create, UUID ownerId) {
        if (!baseCheck.isMy(ownerId, create.getBaseId()))
            throw new RuntimeException("Base is not owner");

        var boat = boatMapper.fromCreate(create, ownerId);
        return boatMapper.toDetail(boatRepository.save(boat));
    }
}
