package ru.poteha.rent.support.request.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.poteha.rent.support.request.SupportRequestRepository;

import java.time.LocalDateTime;

import static ru.poteha.rent.support.request.model.SupportRequestStatus.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupportRequestSchedulers {

    private final SupportRequestRepository supportRequestRepository;

    @Scheduled(cron = "0 0 1 * * *")
    public void closeRequest() {
        supportRequestRepository.findByStatusAndModifiedAfter(OPEN, LocalDateTime.now().minusDays(3)).parallelStream()
                .peek(sr -> sr.setStatus(CLOSED))
                .forEach(supportRequestRepository::save);
    }
}
