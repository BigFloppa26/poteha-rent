package ru.poteha.rent.reserved.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.boat.object.BoatObjectRepository;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject_;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;
import ru.poteha.rent.reserved.ReserveRepository;
import ru.poteha.rent.reserved.ReserveService;
import ru.poteha.rent.reserved.impl.jpa.Reserve;
import ru.poteha.rent.reserved.impl.jpa.ReserveObject_;
import ru.poteha.rent.reserved.impl.jpa.Reserve_;
import ru.poteha.rent.reserved.model.ReserveCreate;
import ru.poteha.rent.reserved.model.ReserveCreate.*;
import ru.poteha.rent.reserved.model.ReserveDetail;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;
import ru.poteha.rent.user.impl.jpa.User_;

import java.time.LocalDateTime;
import java.util.*;


@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveServiceImpl implements ReserveService {
    private final BoatObjectRepository boatRepository;
    private final ReserveRepository reserveRepository;
    private final ReserveMappers reserveMapper;

    @Override
    public Page<ReserveShort> searchBy(ReserveSearch search, Pageable page) {
        return reserveRepository.findBy(Specification.allOf(
                (rt, cq, cb) -> cb.and(
                        cb.between(rt.get(Reserve_.START_RESERVE), search.getStartDate(), search.getEndDate()),
                        cb.between(rt.get(Reserve_.END_RESERVE), search.getStartDate(), search.getEndDate())
                ),
                (rt, cq, cb) -> search.getRenterId() != null
                        ? cb.equal(rt.get(Reserve_.RENTER).get(User_.ID), search.getRenterId())
                        : null
        ), query -> query.page(page).map(reserveMapper::toShort));
    }

    @Override
    public boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats) {
        return reserveRepository.exists((rt, cq, cb) -> cb.and(
                rt.get(Reserve_.OBJECTS).get(ReserveObject_.BOAT).get(BoatObject_.ID).in(boats),
                cb.between(rt.get(Reserve_.START_RESERVE), start, end),
                cb.between(rt.get(Reserve_.END_RESERVE), start, end)
        ));
    }

    @Override
    @Transactional
    public ReserveDetail createReserve(ReserveCreate create, UUID userId) {
        var boatMap = reserveMapper.mapCreateBoat(create.getBoats());
        var optionMap = reserveMapper.mapCreateOptions(boatMap.values());

        if (isReservedTimeByBoats(create.getStartReserve(), create.getEndReserve(), boatMap.keySet()))
            throw new RuntimeException("На указанное время уже есть бронь");
        var boats = boatRepository.findByIdIn(boatMap.keySet());
        if (boats.size() != boatMap.size())
            throw new RuntimeException("Ошибка при бронировании");

        var reserve = reserveMapper.fromCreate(create);
        boats.parallelStream()
                .peek(it -> verifyPoint(reserve, it))
                .peek(it -> reserveMapper.updateReserve(reserve, it, boatMap.get(it.getId())))
                .map(BoatObject::getOptions)
                .flatMap(Collection::stream)
                .peek(it -> reserveMapper.updateReserve(reserve, it, optionMap.get(it.getId())))
                .peek(it -> verifyPoint(reserve, it))
                .forEach(it -> log.debug("Обработана {}", it.getName()));

        return reserveMapper.toDetail(reserveRepository.saveAndFlush(reserve));
    }

    void verifyPoint(Reserve reserve, BoatOption option) {
        this.verifyPoint(reserve, option.getBoat());
    }

    void verifyPoint(Reserve reserve, BoatObject boat) {
        if (reserve.getPoint() != null && reserve.getPoint().getId() != boat.getPoint().getId())
            throw new RuntimeException("Бронь только для одной точки");
        reserveMapper.updateReserve(reserve, boat.getPoint());
    }

}
