package ru.poteha.rent.reserved.reserve.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.boats.boat.impl.jpa.Boat_;
import ru.poteha.rent.reserved.reserve.ReserveCheck;
import ru.poteha.rent.reserved.reserve.ReserveRepository;
import ru.poteha.rent.reserved.reserve.impl.jpa.ReserveObject_;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve_;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
class ReserveChecks implements ReserveCheck {
    private final ReserveRepository reserveRepository;

    @Override
    public boolean isReservedTimeByBoats(LocalDateTime start, LocalDateTime end, Collection<UUID> boats) {
        return reserveRepository.exists((rt, cq, cb) -> cb.and(
                rt.get(Reserve_.OBJECTS).get(ReserveObject_.BOAT).get(Boat_.ID).in(boats),
                cb.between(rt.get(Reserve_.START_RESERVE), start, end),
                cb.between(rt.get(Reserve_.END_RESERVE), start, end)
        ));
    }
}
