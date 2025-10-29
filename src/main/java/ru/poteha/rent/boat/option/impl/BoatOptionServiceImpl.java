package ru.poteha.rent.boat.option.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.boat.option.BoatOptionRepository;
import ru.poteha.rent.boat.option.BoatOptionService;
import ru.poteha.rent.boat.option.model.BoatOptionShort;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoatOptionServiceImpl implements BoatOptionService {
    private final BoatOptionRepository boatOptionRepository;
    private final BoatOptionMappers boatOptionMapper;

    @Override
    public List<BoatOptionShort> getOptionByBoatId(UUID boatId) {
        return boatOptionRepository.findByBoatId(boatId).stream().map(boatOptionMapper::toShort).toList();
    }
}
