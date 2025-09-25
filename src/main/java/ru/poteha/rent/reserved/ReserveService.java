package ru.poteha.rent.reserved;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;

public interface ReserveService {
    Page<ReserveShort> searchBy(ReserveSearch search, Pageable page);
}
