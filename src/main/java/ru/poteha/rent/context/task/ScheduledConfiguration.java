package ru.poteha.rent.context.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;
import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.poteha.rent.confirm.ConfirmRepository;

import javax.sql.DataSource;

@Slf4j
@EnableAsync
@Configuration
@EnableScheduling
@EnableSchedulerLock(defaultLockAtMostFor = "10m")
@ConditionalOnProperty(name = "scheduler.enabled", matchIfMissing = true)
public class ScheduledConfiguration {

    @Bean
    @Profile("postgres")
    public LockProvider jdbcLockProvider(DataSource dataSource) {
        return new JdbcTemplateLockProvider(
                JdbcTemplateLockProvider.Configuration.builder()
                        .withJdbcTemplate(new JdbcTemplate(dataSource))
                        .usingDbTime()
                        .build()
        );
    }
// @Bean
// @Profile("redis")
// public LockProvider lockProvider(ReactiveRedisConnectionFactory connectionFactory) {
// return new ReactiveRedisLockProvider.Builder(connectionFactory)
// //
// //
// //
// .environment("")
// .build();
// }

    @Service
    @Transactional
    @RequiredArgsConstructor
    public static class ScheduledService {

        private final ConfirmRepository confirmRepository;

        @Scheduled(cron = "0 0 0 * * *", zone = "Europe/Moscow")
        @SchedulerLock(name = "scheduledTaskName", lockAtLeastFor = "10s", lockAtMostFor = "30s")
        public void deleteInactiveConfirms() {
            var count = confirmRepository.deleteExpired(System.currentTimeMillis());
            log.info("Deleted {} expired confirms", count);
        }
    }
}