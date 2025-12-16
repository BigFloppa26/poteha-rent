package ru.poteha.rent.context.task;

import jakarta.annotation.PostConstruct;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JpaEventsConfig {

    private final ApplicationEventPublisher eventPublisher;

    public JpaEventsConfig(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @PostConstruct
    public void init() {
        PostEventListener.setEventPublisher(eventPublisher);
    }
}