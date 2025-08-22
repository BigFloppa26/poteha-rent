package ru.poteha.rent.support.request.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.support.request.SupportRequestRepository;
import ru.poteha.rent.support.request.SupportRequestService;
import ru.poteha.rent.support.request.model.SupportRequestCreate;
import ru.poteha.rent.support.request.model.SupportRequestShort;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupportRequestServiceImpl implements SupportRequestService {

    private final SupportRequestMappers requestMapper;
    private final SupportRequestRepository requestRepository;

    @Override
    @Transactional
    public SupportRequestShort createSupportRequest(SupportRequestCreate request, UUID userId) {
        var supportRequest = requestRepository.saveAndFlush(requestMapper.fromCreate(request, userId));
        return requestMapper.toShort(supportRequest);
    }
}
