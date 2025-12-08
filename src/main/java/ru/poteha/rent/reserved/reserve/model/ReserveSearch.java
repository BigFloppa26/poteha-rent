package ru.poteha.rent.reserved.reserve.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class ReserveSearch {
    private UUID renterId;
    private UUID ownerId;
    private UUID baseId;

    private List<UUID> boatId;

    @NotNull
    private LocalDateTime startDate = LocalDateTime.now().minusWeeks(1);
    @NotNull
    private LocalDateTime endDate = LocalDateTime.now().plusWeeks(1);
}
