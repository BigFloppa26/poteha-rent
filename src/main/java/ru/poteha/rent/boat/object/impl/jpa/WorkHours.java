package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
}
