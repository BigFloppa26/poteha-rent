package ru.poteha.rent.reserved.reserve.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class ReserveShort {
    private UUID id;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
