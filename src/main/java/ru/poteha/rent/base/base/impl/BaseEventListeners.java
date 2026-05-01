package ru.poteha.rent.base.base.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.poteha.rent.base.base.BaseRepository;
import ru.poteha.rent.base.base.impl.jpa.Base_;
import ru.poteha.rent.base.base.impl.jpa.Rating_;
import ru.poteha.rent.base.base.model.BaseEvents.RatingUpdateEvent;
import ru.poteha.rent.reserved.reserve.impl.jpa.Mark_;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve_;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class BaseEventListeners {

    private final BaseRepository baseRepository;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void ratingUpdateEvent(RatingUpdateEvent event) {

        baseRepository.update((rt, update, cb) -> {

            var subqueryCount = update.subquery(Long.class);
            var reserveRootCount = subqueryCount.from(Reserve.class);
            subqueryCount.select(cb.count(reserveRootCount))
                    .where(
                            cb.equal(reserveRootCount.get(Reserve_.BASE), rt),
                            cb.isNotNull(reserveRootCount.get(Reserve_.MARK).get(Mark_.VALUE))
                    );

            var subqueryAvg = update.subquery(Double.class);
            var reserveRootAvg = subqueryAvg.from(Reserve.class);
            var ratingPathAvg = reserveRootAvg.get(Reserve_.MARK).get(Mark_.VALUE).as(Double.class);

            subqueryAvg.select(cb.avg(ratingPathAvg))
                    .where(
                            cb.and(
                                    cb.equal(reserveRootAvg.get(Reserve_.BASE), rt),
                                    cb.isNotNull(ratingPathAvg)
                            )
                    );

            var ratingField = rt.get(Base_.RATING);

            update.<Double>set(ratingField.get(Rating_.VALUE), subqueryAvg);
            update.<Long>set(ratingField.get(Rating_.COUNT_MARK), subqueryCount);
            update.set(ratingField.get(Rating_.UPDATED), LocalDateTime.now());

            return cb.and(
                    cb.equal(rt.get(Base_.ID), event.getBaseId()),
                    cb.greaterThan(subqueryCount, 0L)
            );
        });
    }
}