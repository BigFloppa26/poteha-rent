package ru.poteha.rent.reserved;

import java.time.LocalDateTime;
import java.util.UUID;

public interface ReserveService {
    boolean isReserved(UUID boatId, LocalDateTime startDate, LocalDateTime endDate);
}
