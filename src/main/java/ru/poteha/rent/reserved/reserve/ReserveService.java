package ru.poteha.rent.reserved.reserve;

import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveModify.ReserveEvaluate;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;

import java.util.List;
import java.util.UUID;

public interface ReserveService {
    Page<@NonNull ReserveShort> searchBy(ReserveSearch search, Pageable page);

    List<ReserveByDateShort> searchBy(ReserveSearch search, Sort sort);

    ReserveDetail createReserve(ReserveCreate reserve, UUID userId);

    void verifyAndConfirm(UUID id, UUID ownerId);

    void verifyAndCanceled(UUID id, UUID userId);

    void evaluate(UUID reserveId, ReserveEvaluate request);
}