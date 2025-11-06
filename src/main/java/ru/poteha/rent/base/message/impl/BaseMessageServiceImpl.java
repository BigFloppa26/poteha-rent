package ru.poteha.rent.base.message.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.message.BaseMessageRepository;
import ru.poteha.rent.base.message.BaseMessageService;
import ru.poteha.rent.base.message.model.BaseMessageCreate;
import ru.poteha.rent.base.message.model.BaseMessageException;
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

    @Override
    @Transactional
    public void replyMessage(UUID baseId, UUID messageId, UUID ownerId, BaseMessageCreate model) {
        var baseMessage = baseMessageRepository.findById(messageId).orElseThrow(BaseMessageException.NotFound::new);
        if (baseMessage.getBase().getId() != baseId)
            throw new BaseMessageException.WrongBase();
        if (baseMessage.getBase().getOwner().getId() != ownerId)
            throw new BaseMessageException.NotOwnerBase();
        baseMessageMapper.setReply(baseMessage, model, baseId, ownerId);
        baseMessageRepository.save(baseMessage);
    }

    @Override
    public void sendMessage(UUID baseId, UUID userId, BaseMessageCreate model) {
        baseMessageRepository.save(baseMessageMapper.fromCreate(model, baseId, userId));
    }
}
