package ru.poteha.rent.base.base.impl;

import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
import ru.poteha.rent.base.base.model.BaseCreate;
import ru.poteha.rent.base.base.model.BaseDetail;
import ru.poteha.rent.base.base.model.BaseSearch;
import ru.poteha.rent.base.base.model.BaseShort;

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