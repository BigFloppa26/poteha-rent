package ru.poteha.rent.reserved.message.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import ru.poteha.rent.reserved.message.ReserveMessageRepository;
import ru.poteha.rent.reserved.message.ReserveMessageService;
import ru.poteha.rent.reserved.message.model.ReserveMessageCreate;
import ru.poteha.rent.reserved.message.model.ReserveMessageShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveMessageServiceImpl implements ReserveMessageService {
    private final ReserveMessageRepository reserveMessageRepository;
    private final ReserveMessageMappers reserveMessageMapper;

    @Async
    @Override
    public void sendMessage(UUID reserveId, UUID userId, ReserveMessageCreate create) {
        reserveMessageRepository.save(reserveMessageMapper.fromCreate(create, reserveId, userId));
    }

    @Override
    public Page<ReserveMessageShort> getByReserve(UUID reserveId, UUID userId, Pageable pageable) {
        return reserveMessageRepository.findByReserveId(reserveId, pageable).map(it -> reserveMessageMapper.toShort(it, userId));
    }
}
