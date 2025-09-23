package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalTime;
import java.util.List;

@Setter
@Getter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class WorkHours {
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> monday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> tuesday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> wednesday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> thursday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> friday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> saturday;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<LocalTime> sunday;
}
