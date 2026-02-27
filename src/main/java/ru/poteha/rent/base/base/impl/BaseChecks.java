package ru.poteha.rent.base.base.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.base.base.BaseCheck;
import ru.poteha.rent.base.base.BaseRepository;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
class BaseChecks implements BaseCheck {
    private final BaseRepository baseRepository;

    @Override
    public boolean isMy(UUID ownerId, UUID baseId) {
        return baseRepository.existsByIdAndOwnerId(baseId, ownerId);
    }
}
