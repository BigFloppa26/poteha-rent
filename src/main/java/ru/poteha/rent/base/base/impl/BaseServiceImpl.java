package ru.poteha.rent.base.base.impl;

import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.geolatte.geom.G2D;
import org.geolatte.geom.Point;
import org.geolatte.geom.Positions;
import org.geolatte.geom.crs.CoordinateReferenceSystems;
import org.hibernate.spatial.CommonSpatialFunction;
import org.springframework.data.geo.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.base.base.BaseRepository;
import ru.poteha.rent.base.base.BaseService;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.base.impl.jpa.Base_;
import ru.poteha.rent.base.base.impl.jpa.Rating_;
import ru.poteha.rent.base.base.impl.jpa.WorkHours_;
import ru.poteha.rent.base.base.model.*;
import ru.poteha.rent.base.base.model.BaseModify.BaseUpdate;
import ru.poteha.rent.user.model.Role;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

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
    public List<BaseShort> findBasesBySearch(BaseSearch search) {
        var listBases = baseRepository.findAll(
                Specification.allOf(
                        (rt, cq, cb) -> {

                            rt.fetch(Base_.OWNER, JoinType.LEFT);

                            return cb.and(
                                    cb.equal(rt.get(Base_.ENABLED), true),
                                    cb.lessThanOrEqualTo(
                                            cb.function(
                                                    CommonSpatialFunction.ST_DISTANCE.name(),
                                                    Double.class,
                                                    rt.get(Base_.POINT),
                                                    cb.literal(search.getPoint())
                                            ), Math.toDegrees(search.getDistance().getNormalizedValue())
                                    )
                            );
                        },
                        (rt, cq, cb) -> search.isHasPhoto()
                                ? cb.gt(cb.function("length", Integer.class, rt.get(Base_.PHOTOS)), 0)
                                : null,
                        (rt, cq, cb) -> {
                            var dayPredicates = search.getWorkingDay().stream()
                                    .map(dayOfWeek -> {
                                        var dayField = getDayField(dayOfWeek, rt);
                                        if (dayField == null) {
                                            return null;
                                        }
                                        return cb.or(
                                                cb.isNull(dayField.get(WorkHours_.START_TIME)),
                                                cb.isNull(dayField.get(WorkHours_.END_TIME)),
                                                cb.and(
                                                        cb.lessThanOrEqualTo(dayField.get(WorkHours_.START_TIME), search.getEndTime()),
                                                        cb.greaterThanOrEqualTo(dayField.get(WorkHours_.END_TIME), search.getStartTime())
                                                )
                                        );
                                    })
                                    .filter(Objects::nonNull)
                                    .toList();

                            if (dayPredicates.isEmpty()) {
                                return null;
                            }
                            return cb.and(dayPredicates.toArray(new Predicate[0]));
                        },
                        (rt, cq, cb) ->
                                search.getRating() != null
                                        ? cb.ge(rt.get(Base_.RATING).get(Rating_.VALUE), search.getRating())
                                        : null
                )
        );
        return listBases.stream()
                .map(baseMapper::toShort)
                .collect(Collectors.toList());
    }

    @Override
    public BaseDetail searchBaseById(UUID baseId, List<Role> userRoles) {

        var base = baseRepository.findOne(
                (rt, cq, cb) -> {

                    rt.fetch(Base_.OWNER, JoinType.LEFT);
                    rt.fetch(Base_.FAVORITES, JoinType.LEFT);
                    rt.fetch(Base_.MESSAGES, JoinType.LEFT);

                    return cb.equal(rt.get(Base_.ID), baseId);
                }
        ).orElseThrow(BaseException.NotFound::new);

        if (!userRoles.contains(Role.ADMIN)) {
            if (!base.isEnabled()) {
                throw new BaseException.NotFound();
            }
        }
        return baseMapper.toDetail(base);
    }

    @Override
    public void updateBase(UUID baseId, BaseUpdate request) {
        var result = baseRepository.update((rt, cu, cb) -> {

            if (request.getPhoneNumber() != null && !request.getPhoneNumber().isBlank()) {
                cu.set(rt.get(Base_.PHONE_NUMBER), request.getPhoneNumber());
            }
            if (request.getName() != null && !request.getName().isBlank()) {
                cu.set(rt.get(Base_.NAME), request.getName());
            }
            if (request.getDescription() != null && !request.getDescription().isBlank()) {
                cu.set(rt.get(Base_.DESCRIPTION), request.getDescription());
            }
            if (request.getLongitude() != null && request.getLatitude() != null) {
                cu.set(rt.get(Base_.POINT), new Point<>(
                        Positions.mkPosition(G2D.class, request.getLongitude(), request.getLatitude()),
                        CoordinateReferenceSystems.WGS84));
            }
            Optional.ofNullable(request.getMonday()).ifPresent(value -> cu.set(rt.get(Base_.MONDAY), value));
            Optional.ofNullable(request.getTuesday()).ifPresent(value -> cu.set(rt.get(Base_.TUESDAY), value));
            Optional.ofNullable(request.getWednesday()).ifPresent(value -> cu.set(rt.get(Base_.WEDNESDAY), value));
            Optional.ofNullable(request.getThursday()).ifPresent(value -> cu.set(rt.get(Base_.THURSDAY), value));
            Optional.ofNullable(request.getFriday()).ifPresent(value -> cu.set(rt.get(Base_.FRIDAY), value));
            Optional.ofNullable(request.getSaturday()).ifPresent(value -> cu.set(rt.get(Base_.SATURDAY), value));
            Optional.ofNullable(request.getSunday()).ifPresent(value -> cu.set(rt.get(Base_.SUNDAY), value));

            return cb.equal(rt.get(Base_.ID), baseId);
        });
        if (result != 1) throw new BaseException.NotFound();
    }


    private Path<LocalTime> getDayField(DayOfWeek day, Root<Base> rt) {
        return switch (day) {
            case MONDAY -> rt.get(Base_.MONDAY);
            case TUESDAY -> rt.get(Base_.TUESDAY);
            case WEDNESDAY -> rt.get(Base_.WEDNESDAY);
            case THURSDAY -> rt.get(Base_.THURSDAY);
            case FRIDAY -> rt.get(Base_.FRIDAY);
            case SATURDAY -> rt.get(Base_.SATURDAY);
            case SUNDAY -> rt.get(Base_.SUNDAY);
        };
    }
}