package ru.poteha.rent.reserved;

import ru.poteha.rent.reserved.impl.jpa.Reserve;
import ru.poteha.rent.reserved.model.ReserveDetail;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

public interface ReserveMapper {
    void updateSearch(ReserveSearch search, List<Role> userRoles, UUID userId);

    ReserveShort toShort(Reserve reserve);

    ReserveDetail toDetail(Reserve reserve);
}
