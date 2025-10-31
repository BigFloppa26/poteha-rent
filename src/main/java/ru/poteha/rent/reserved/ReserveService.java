package ru.poteha.rent.reserved;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.reserved.model.ReserveCreate;
import ru.poteha.rent.reserved.model.ReserveDetail;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

public interface ReserveService {
    Page<ReserveShort> searchBy(ReserveSearch search, Pageable page);

    boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats);

    ReserveDetail createReserve(ReserveCreate reserve, UUID userId);
}
