package ru.poteha.rent.reserved.reserve.impl;

import jakarta.persistence.criteria.JoinType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor.SpecificationFluentQuery;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.base.impl.jpa.Base_;
import ru.poteha.rent.boats.boat.BoatRepository;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.boat.impl.jpa.Boat_;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;
import ru.poteha.rent.reserved.reserve.ReserveRepository;
import ru.poteha.rent.reserved.reserve.ReserveService;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.impl.jpa.ReserveObject_;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve_;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;
import ru.poteha.rent.user.impl.jpa.User_;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveServiceImpl implements ReserveService {
    private final ReserveRepository reserveRepository;
    private final BoatRepository boatRepository;
    private final ReserveMappers reserveMapper;

    @Override
    public Page<@NonNull ReserveShort> searchBy(ReserveSearch search, Pageable page) {
        return findBySearch(search, spec -> spec.page(page)).map(reserveMapper::toShort);
    }

    @Override
    public boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats) {
        return reserveRepository.exists((rt, cq, cb) -> cb.and(
                rt.get(Reserve_.OBJECTS).get(ReserveObject_.BOAT).get(Boat_.ID).in(boats),
                cb.between(rt.get(Reserve_.START_RESERVE), start, end),
                cb.between(rt.get(Reserve_.END_RESERVE), start, end)
        ));
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ReserveDetail createReserve(ReserveCreate create, UUID userId) {
        var boatMap = reserveMapper.mapCreateBoat(create.getBoats());
        var optionMap = reserveMapper.mapCreateOptions(boatMap.values());

        if (isReservedTimeByBoats(create.getStartReserve(), create.getEndReserve(), boatMap.keySet()))
            throw new ReserveException.ReserveIsBusy();
        var boats = boatRepository.findAllById(boatMap.keySet());
        if (boats.size() != boatMap.size())
            throw new ReserveException.BoatNotFound();

        var reserve = reserveMapper.fromCreate(create);
        for (var boat : boats) {
            verifyBase(reserve, boat);
            reserveMapper.updateReserve(reserve, boat, boatMap.get(boat.getId()));
            if (boat.getOptions() != null) for (var option : boat.getOptions()) {
                reserveMapper.updateReserve(reserve, option, optionMap.get(option.getId()));
                verifyBase(reserve, option);
            }
        }
        return reserveMapper.toDetail(reserveRepository.save(reserve));
    }

    @Override
    public List<ReserveByDateShort> searchMapBy(ReserveSearch search, Sort sort) {
        if (search.getStartDate().toLocalDate().until(search.getEndDate().toLocalDate(), ChronoUnit.DAYS) > 7)
            throw new ReserveException.IncorrectDateRange();

        var result = new ArrayList<ReserveByDateShort>();
        findBySearch(search, query -> query.sortBy(sort).all())
                .stream()
                .flatMap(it -> reserveMapper.datesUntil(it).map(date -> Pair.of(date, it)))
                .filter(pair -> search.getEndDate().toLocalDate().isAfter(pair.getFirst()))
                .filter(pair -> search.getStartDate().toLocalDate().isBefore(pair.getFirst()))
                .collect(groupingBy(Pair::getFirst, () -> map(search), mapping(Pair::getSecond, toSet())))
                .forEach((date, reserves) -> result.add(reserveMapper.toReserveByDateShort(date, reserves)));
        return result;
    }

    void verifyBase(Reserve reserve, BoatOption option) {
        this.verifyBase(reserve, option.getBoat());
    }

    void verifyBase(Reserve reserve, Boat boat) {
        if (boat.getBase() == null)
            throw new ReserveException.BoatNotFound();
        if (reserve.getBase() != null && reserve.getBase().getId() != boat.getBase().getId())
            throw new ReserveException.OnlySinglePoint();
        reserveMapper.updateReserve(reserve, boat.getBase());
    }

    <T> T findBySearch(ReserveSearch search, Function<? super SpecificationFluentQuery<@NonNull Reserve>, T> query) {
        return reserveRepository.findBy(Specification.allOf(
                (rt, cq, cb) -> cb.and(
                        cb.between(rt.get(Reserve_.START_RESERVE), search.getStartDate(), search.getEndDate()),
                        cb.between(rt.get(Reserve_.END_RESERVE), search.getStartDate(), search.getEndDate())
                ),
                (rt, cq, cb) -> {
                    rt.fetch(Reserve_.RENTER, JoinType.LEFT);
                    return search.getRenterId() != null
                            ? cb.equal(rt.get(Reserve_.RENTER).get(User_.ID), search.getRenterId())
                            : null;
                },
                (rt, cq, cb) -> {
                    rt.fetch(Reserve_.BASE, JoinType.LEFT);
                    return search.getBaseId() != null
                            ? cb.equal(rt.get(Reserve_.BASE).get(Base_.ID), search.getBaseId())
                            : null;
                }
        ), query);
    }

    Map<LocalDate, Set<Reserve>> map(ReserveSearch search) {
        return reserveMapper.datesUntil(search).collect(Collectors.toMap(date -> date, _ -> new HashSet<>()));
    }
}