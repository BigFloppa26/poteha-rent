package ru.poteha.rent.itemstatic.option.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.itemstatic.option.OptionRepository;
import ru.poteha.rent.itemstatic.option.OptionService;
import ru.poteha.rent.itemstatic.option.model.*;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OptionServiceImpl implements OptionService {
    private final OptionRepository optionRepository;
    private final OptionMappers optionMapper;

    @Override
    public OptionDetail getById(UUID id) {
        return optionRepository.findById(id).map(optionMapper::toDetail).orElseThrow(OptionException.NotFound::new);
    }

    @Override
    @Transactional
    public OptionShort create(OptionCreate model) {
        if (!optionRepository.existsByName(model.getName()))
            throw new OptionException.AlreadyExists();

        var option = optionRepository.save(optionMapper.fromCreate(model));
        return optionMapper.toShort(option);
    }

    @Override
    @Transactional
    public OptionShort modify(UUID id, OptionCreate model) {
        var option = optionRepository.findById(id).orElseThrow(OptionException.NotFound::new);
        optionMapper.update(option, model);
        return optionMapper.toShort(optionRepository.save(option));
    }

    @Override
    public Page<OptionShort> searchBy(OptionSearch search, Pageable page) {
        return optionRepository.findBy((root, query, builder) -> {
            return builder.conjunction();
        }, query -> query.page(page).map(optionMapper::toShort));
    }

}
