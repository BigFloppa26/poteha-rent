package ru.poteha.rent.reserved.reserve.model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class ReserveCreate {
    @NotEmpty
    private List<ReserveCreateBoat> boats;

    @Future
    private LocalDateTime startReserve;
    @Future
    private LocalDateTime endReserve;

    @Setter
    @Getter
    public static class ReserveCreateBoat {
        @NotNull
        private UUID id;
        private List<ReserveCreateOption> options;
    }

    @Setter
    @Getter
    public static class ReserveCreateOption {
        @NotNull
        private UUID id;
    }
}
