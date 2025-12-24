package ru.poteha.rent.context.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.VirtualThreadTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class ExecutorConfiguration {

    @Bean
    Executor asyncExecutor() {
        return new SimpleAsyncTaskExecutor();
    }

    @Bean
    Executor scheduleExecutor() {
        return new SimpleAsyncTaskExecutor();
    }

    @Bean
    Executor webSocketExecutor() {
        return new VirtualThreadTaskExecutor();
    }

}
