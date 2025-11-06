package ru.poteha.rent.reserved.reserve.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class ReserveDetail {
    private UUID id;

    private LocalDateTime created;
    private LocalDateTime modified;

    private LocalDateTime startReserve;
    private LocalDateTime endReserve;

    private ReserveStatus status;

    private List<ReserveBoatDetail> boats;

    @Setter
    @Getter
    public static class ReserveBoatDetail {
        private UUID id;
        private String name;
        private List<ReserveOptionDetail> options;
    }

    @Setter
    @Getter
    public static class ReserveOptionDetail {
        private UUID id;
        private String name;
    }
}
