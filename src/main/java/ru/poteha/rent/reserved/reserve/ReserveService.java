package ru.poteha.rent.reserved.reserve;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.reserved.reserve.model.ReserveCreate;
import ru.poteha.rent.reserved.reserve.model.ReserveDetail;
import ru.poteha.rent.reserved.reserve.model.ReserveSearch;
import ru.poteha.rent.reserved.reserve.model.ReserveShort;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

public interface ReserveService {
    Page<ReserveShort> searchBy(ReserveSearch search, Pageable page);

    boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats);

    ReserveDetail createReserve(ReserveCreate reserve, UUID userId);
}
