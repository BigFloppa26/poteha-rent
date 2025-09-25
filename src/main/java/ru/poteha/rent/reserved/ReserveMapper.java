package ru.poteha.rent.reserved;

import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

public interface ReserveMapper {
    void updateSearch(ReserveSearch search, List<Role> userRoles, UUID userId);
}
