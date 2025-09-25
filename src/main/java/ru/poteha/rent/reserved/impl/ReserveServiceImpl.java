package ru.poteha.rent.reserved.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject_;
import ru.poteha.rent.reserved.ReserveRepository;
import ru.poteha.rent.reserved.ReserveService;
import ru.poteha.rent.reserved.impl.jpa.ReserveBoat_;
import ru.poteha.rent.reserved.impl.jpa.Reserve_;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;
import ru.poteha.rent.user.impl.jpa.User_;


@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveServiceImpl implements ReserveService {
    private final ReserveRepository reserveRepository;
    private final ReserveMappers reserveMapper;

    @Override
    public Page<ReserveShort> searchBy(ReserveSearch search, Pageable page) {
        return reserveRepository.findBy(Specification.allOf(
                (rt, cq, cb) -> search.getBoatId() != null
                        ? rt.get(Reserve_.BOATS).get(ReserveBoat_.BOAT).get(BoatObject_.ID).in(search.getBoatId())
                        : null,
                (rt, cq, cb) -> cb.and(
                        cb.between(rt.get(Reserve_.START_RESERVE), search.getStartDate(), search.getEndDate()),
                        cb.between(rt.get(Reserve_.END_RESERVE), search.getStartDate(), search.getEndDate())
                ),
                (rt, cq, cb) -> search.getRenterId() != null
                        ? cb.equal(rt.get(Reserve_.RENTER).get(User_.ID), search.getRenterId())
                        : null,
                (rt, cq, cb) -> search.getOwnerId() != null
                        ? cb.equal(rt.get(Reserve_.OWNER).get(User_.ID), search.getOwnerId())
                        : null
        ), query -> query.page(page).map(reserveMapper::toShort));
    }

}
