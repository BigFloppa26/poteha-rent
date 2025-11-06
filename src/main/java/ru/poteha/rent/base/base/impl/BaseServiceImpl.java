package ru.poteha.rent.base.base.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.base.BaseRepository;
import ru.poteha.rent.base.base.BaseService;
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BaseServiceImpl implements BaseService {
    private final BaseRepository baseRepository;
    private final BaseMappers baseMapper;

    @Override
    @Transactional
    public BaseDetail createBase(BaseCreate model, UUID ownerId) {
        var base = baseMapper.fromCreate(model, ownerId);
        return baseMapper.toDetail(baseRepository.save(base));
    }

    @Override
    public boolean isMyBase(UUID ownerId, UUID baseId) {
        return baseRepository.existsByIdAndOwnerId(baseId, ownerId);
    }
}
