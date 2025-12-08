package ru.poteha.rent.reserved.reserve;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface ReserveService {
    Page<ReserveShort> searchBy(ReserveSearch search, Pageable page);

    boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats);

    ReserveDetail createReserve(ReserveCreate reserve, UUID userId);

    List<ReserveByDateShort> searchMapBy(ReserveSearch search, Sort sort);
}
