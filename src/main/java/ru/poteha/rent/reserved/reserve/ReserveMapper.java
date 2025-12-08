package ru.poteha.rent.reserved.reserve;

import ru.poteha.rent.base.base.impl.jpa.WorkHours;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.model.ReserveDetail;
import ru.poteha.rent.reserved.reserve.model.ReserveSearch;
import ru.poteha.rent.reserved.reserve.model.ReserveShort;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;
import ru.poteha.rent.user.model.Role;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ReserveMapper {
    void updateSearch(ReserveSearch search, List<Role> userRoles, UUID userId);

    ReserveShort toShort(Reserve reserve);

    ReserveDetail toDetail(Reserve reserve);

    ReserveByDateShort toReserveByDateShort(LocalDate date, List<Reserve> reserves, WorkHours workHours);
}
