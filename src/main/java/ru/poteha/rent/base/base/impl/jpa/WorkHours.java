package ru.poteha.rent.base.base.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.SortedSet;

@Setter
@Getter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class WorkHours {
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> monday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> tuesday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> wednesday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> thursday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> friday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> saturday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private SortedSet<LocalTime> sunday;

    public SortedSet<LocalTime> getByDay(DayOfWeek dayOfWeek) {
        return switch (dayOfWeek) {
            case MONDAY -> monday;
            case TUESDAY -> tuesday;
            case WEDNESDAY -> wednesday;
            case THURSDAY -> thursday;
            case FRIDAY -> friday;
            case SATURDAY -> saturday;
            case SUNDAY -> sunday;
        };
    }
}