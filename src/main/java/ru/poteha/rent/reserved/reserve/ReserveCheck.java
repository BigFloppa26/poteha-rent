package ru.poteha.rent.reserved.reserve;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

public interface ReserveCheck {
    boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats);
}
