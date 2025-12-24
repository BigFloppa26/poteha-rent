package ru.poteha.rent.context.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.SimpleAsyncTaskScheduler;

import java.util.concurrent.Executor;

@Slf4j
@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class ScheduledConfiguration {

    @Bean
    TaskScheduler taskScheduler(LockProvider lockProvider, Executor scheduleExecutor) {
        var scheduler = new SimpleAsyncTaskScheduler();
        scheduler.setTargetTaskExecutor(scheduleExecutor);
        scheduler.setTaskDecorator(runnable -> lockProvider.lock(runnable) ? runnable : null);
        scheduler.setErrorHandler(error -> log.error("Ошибка фонового процесса: ", error));
        return scheduler;
    }

    @Bean
    LockProvider dbLockProvider(JdbcTemplate jdbcTemplate) {
        return task -> jdbcTemplate.update("""
                insert into app_task (id, locked) values (?, now() + interval '10 seconds')\s
                on conflict (id) do update set locked = now() + interval '10 seconds'\s
                where app_task.locked <= now()
                """.trim(), task) > 0;
    }

    interface LockProvider {

        Boolean lock(String task);

        default boolean lock(Runnable runnable) {
            return lock(runnable.toString().replaceAll(".*\\.([^.]+\\.[^.]+)$", "$1"));
        }
    }
}