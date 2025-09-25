package ru.poteha.rent.reserved.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.reserved.ReserveMapper;
import ru.poteha.rent.reserved.impl.jpa.Reserve;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
class ReserveMappers implements ReserveMapper {
    @Override
    public void updateSearch(ReserveSearch search, List<Role> userRoles, UUID userId) {
        if (userRoles.contains(Role.RENTER) && userRoles.size() == 1) {
            search.setRenterId(userId);
        }
        if (userRoles.contains(Role.OWNER) && userRoles.size() > 1) {
            search.setOwnerId(userId);
        }
    }

    public ReserveShort toShort(Reserve reserve) {
        var target = new ReserveShort();
        target.setId(reserve.getId());
        return target;
    }
}
