package ru.poteha.rent.boat.base.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.base.BoatBaseRepository;
import ru.poteha.rent.boat.base.BoatBaseService;
import ru.poteha.rent.boat.base.model.BoatBaseCreate;
import ru.poteha.rent.boat.base.model.BoatBaseDetail;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatBaseServiceImpl implements BoatBaseService {
    private final BoatBaseRepository baseRepository;
    private final BoatBaseMappers baseMapper;

    @Override
    @Transactional
    public BoatBaseDetail createBase(BoatBaseCreate create, UUID ownerId) {
        var base = baseMapper.fromCreate(create, ownerId);
        return baseMapper.toDetail(baseRepository.save(base));
    }
}
