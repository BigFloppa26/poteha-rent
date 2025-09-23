package ru.poteha.rent.reserved.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.poteha.rent.reserved.ReserveRepository;
import ru.poteha.rent.reserved.ReserveService;
import ru.poteha.rent.reserved.impl.jpa.ReserveDetails_;
import ru.poteha.rent.reserved.impl.jpa.Reserve_;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReserveServiceImpl implements ReserveService {
    private final ReserveRepository reserveRepository;

    @Override
    public boolean isReserved(UUID boatId, LocalDateTime startDate, LocalDateTime endDate) {
        return reserveRepository.exists((root, cq, cb) -> cb.and(
                cb.equal(root.get(Reserve_.DETAILS).get(ReserveDetails_.BOAT), boatId),
                cb.between(root.get(Reserve_.START_RESERVE), startDate, endDate),
                cb.between(root.get(Reserve_.END_RESERVE), startDate, endDate)
        ));
    }
}
