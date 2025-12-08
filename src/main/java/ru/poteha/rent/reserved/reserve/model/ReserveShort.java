package ru.poteha.rent.reserved.reserve.model;

import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@RequiredArgsConstructor
public class ReserveShort {
    private UUID id;
    private UUID boatId;
    private LocalTime startTime;
    private LocalTime endTime;

    @Getter
    @Setter
    @RequiredArgsConstructor
    public static class ReserveByDateShort {
        private LocalDate date;
        private DayOfWeek dayOfWeek;
        private List<ReserveShort> reserve;
    }
}
