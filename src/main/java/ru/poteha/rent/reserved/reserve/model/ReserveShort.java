package ru.poteha.rent.reserved.reserve.model;

import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class ReserveShort {
    private UUID id;
    private UUID boatId;
    private LocalDateTime start;
    private LocalDateTime end;

    @Getter
    @Setter
    public static class ReserveByDateShort {
        private LocalDate date;
        private DayOfWeek dayOfWeek;
        private List<ReserveByTimeShort> reserves;
    }

    @Getter
    @Setter
    public static class ReserveByTimeShort {
        private UUID id;
        private LocalTime startTime;
        private LocalTime endTime;
    }
}
