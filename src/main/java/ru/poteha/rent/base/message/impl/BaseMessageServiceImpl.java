package ru.poteha.rent.base.message.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.poteha.rent.base.message.BaseMessageMapper;
import ru.poteha.rent.base.message.BaseMessageRepository;
import ru.poteha.rent.base.message.BaseMessageService;
import ru.poteha.rent.base.message.model.BaseMessageShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BaseMessageServiceImpl implements BaseMessageService {
    private final BaseMessageRepository baseMessageRepository;
    private final BaseMessageMappers baseMessageMapper;

    @Override
    public Page<BaseMessageShort> getByBaseId(UUID baseId, Pageable page) {
        return baseMessageRepository.findByBaseId(baseId, page).map(baseMessageMapper::toShort);
    }
}
