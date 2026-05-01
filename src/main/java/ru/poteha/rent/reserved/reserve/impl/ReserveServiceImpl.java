package ru.poteha.rent.reserved.reserve.impl;

import jakarta.persistence.criteria.JoinType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor.SpecificationFluentQuery;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.base.impl.jpa.Base_;
import ru.poteha.rent.base.base.model.BaseEvents.RatingUpdateEvent;
import ru.poteha.rent.boats.boat.BoatRepository;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;
import ru.poteha.rent.reserved.reserve.ReserveRepository;
import ru.poteha.rent.reserved.reserve.ReserveService;
import ru.poteha.rent.reserved.reserve.impl.jpa.Mark;
import ru.poteha.rent.reserved.reserve.impl.jpa.Mark_;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve_;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveModify.ReserveEvaluate;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByTimeShort;
import ru.poteha.rent.user.impl.jpa.User_;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveServiceImpl implements ReserveService {

    @Value("${reserve.status.confirmed.wait}")
    private Duration reserveConfirmationTime;
    @Value("${reserve.status.canceled.wait}")
    private Duration reserveCanceledTime;
    @Value("${reserve.waitingTimeForAssessment}")
    private Duration waitingTimeForAssessment;

    private final ApplicationEventPublisher applicationEventPublisher;
    private final ReserveRepository reserveRepository;
    private final BoatRepository boatRepository;
    private final ReserveMappers reserveMapper;
    private final ReserveChecks reserveCheck;

    @Override
    public Page<@NonNull ReserveShort> searchBy(ReserveSearch search, Pageable page) {
        return findBySearch(search, spec -> spec.page(page)).map(reserveMapper::toShort);
    }

    @Override
    public List<ReserveByDateShort> searchBy(ReserveSearch search, Sort sort) {
        if (search.getStartDate().toLocalDate().until(search.getEndDate().toLocalDate(), ChronoUnit.DAYS) > 7)
            throw new ReserveException.IncorrectDateRange();

        var datesMap = datesMap(search, Comparator.comparing(ReserveByTimeShort::getStartTime));
        findBySearch(search, q -> q.sortBy(sort).all()).forEach(it -> reserveMapper.datesUntil(it).forEach(date -> {
            datesMap.computeIfPresent(date, (_, reserves) -> {
                reserves.add(reserveMapper.toReserveByTimeShort(date, it));
                return reserves;
            });
        }));
        return reserveMapper.mapToList(datesMap);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ReserveDetail createReserve(ReserveCreate create, UUID userId) {
        var boatMap = reserveMapper.mapCreateBoat(create.getBoats());
        var optionMap = reserveMapper.mapCreateOptions(boatMap.values());

        if (reserveCheck.isReservedTimeByBoats(create.getStartReserve(), create.getEndReserve(), boatMap.keySet()))
            throw new ReserveException.ReserveIsBusy();
        var boats = boatRepository.findAllById(boatMap.keySet());
        if (boats.size() != boatMap.size())
            throw new ReserveException.BoatNotFound();

        var reserve = reserveMapper.fromCreate(create, userId);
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
    @Transactional
    public void verifyAndConfirm(UUID reserveId, UUID ownerId) {
        reserveRepository.findOne((rt, cq, cb) -> cb.and(
                        cb.equal(rt.get(Reserve_.ID), reserveId),
                        cb.between(rt.get(Reserve_.CREATED), now().minus(reserveConfirmationTime), now())
                )
        ).ifPresent(reserve -> {

            if (!reserve.getBase().getOwner().getId().equals(ownerId))
                throw new AccessDeniedException("Доступ запрещён");
            if (!reserve.getStatus().equals(ReserveStatus.PENDING))
                throw new ReserveException.ConfirmException();

            reserve.setStatus(ReserveStatus.CONFIRMED);
            reserveRepository.save(reserve);
        });
    }

    @Override
    @Transactional
    public void verifyAndCanceled(UUID reserveId, UUID ownerId) {
        reserveRepository.findOne((rt, cq, cb) -> cb.and(
                        cb.equal(rt.get(Reserve_.ID), reserveId),
                        cb.between(rt.get(Reserve_.CREATED), now().minus(reserveCanceledTime), now())
                )
        ).ifPresent(reserve -> {

            if (!reserve.getBase().getOwner().getId().equals(ownerId))
                throw new AccessDeniedException("Доступ запрещён");
            if (!reserve.getStatus().equals(ReserveStatus.PENDING))
                throw new ReserveException.CanceledException();

            reserve.setStatus(ReserveStatus.CANCELED);
            reserveRepository.save(reserve);
        });
    }

    @Override
    @Transactional
    public void evaluate(UUID reserveId, ReserveEvaluate request) {
        reserveRepository.findById(reserveId).ifPresent(reserve -> {

            if (reserve.getMark() != null)
                throw new ReserveException.MarkIsAlreadyExists();
            if (reserve.getCreated().isBefore(now().minus(waitingTimeForAssessment)))
                throw new ReserveException.TimeIsExpire();

            long result;
            if (reserve.getStatus().equals(ReserveStatus.CANCELED)) {
                result = updateMark(reserveId, request, MarkType.DECLINE);
            } else if (reserve.getStatus().equals(ReserveStatus.CONFIRMED)) {
                result = updateMark(reserveId, request, MarkType.FINISH);
            } else
                throw new ReserveException.IncorrectReserveStatusForEvaluate();

            if (result <= 0) throw new ReserveException.UpdateMarkException();

            applicationEventPublisher.publishEvent(new RatingUpdateEvent(reserve.getBase().getId()));
        });
    }

    private long updateMark(UUID reserveId, ReserveEvaluate request, MarkType markType) {

        return reserveRepository.update((rt, cu, cb) -> {

            cu.set(rt.get(Reserve_.MARK).get(Mark_.VALUE), request.getValue())
                    .set(rt.get(Reserve_.MARK).get(Mark_.MESSAGE), request.getMessage())
                    .set(rt.get(Reserve_.MARK).get(Mark_.CREATED), now())
                    .set(rt.get(Reserve_.MARK).get(Mark_.TYPE), markType);

            return cb.and(
                    cb.equal(rt.get(Reserve_.ID), reserveId),
                    cb.between(rt.get(Reserve_.CREATED), now().minus(waitingTimeForAssessment), now()),
                    cb.isNull(rt.get(Reserve_.MARK).get(Mark_.VALUE)),
                    cb.isNull(rt.get(Reserve_.MARK).get(Mark_.MESSAGE))
            );
        });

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

    Map<LocalDate, SortedSet<ReserveByTimeShort>> datesMap(ReserveSearch search, Comparator<ReserveByTimeShort> c) {
        return reserveMapper.datesUntil(search).collect(Collectors.toMap(date -> date, _ -> new TreeSet<>(c)));
    }
}
