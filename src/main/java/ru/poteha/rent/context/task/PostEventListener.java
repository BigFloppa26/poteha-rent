package ru.poteha.rent.context.task;

import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import lombok.Setter;
import org.springframework.context.ApplicationEventPublisher;

public class PostEventListener {

    @Setter
    private static ApplicationEventPublisher eventPublisher;

    @PostPersist
    public void postPersist(Object entity) {
        publishEvent(entity, "POST_PERSIST");
    }

    @PostUpdate
    public void postUpdate(Object entity) {
        publishEvent(entity, "POST_UPDATE");
    }

    @PostRemove
    public void postRemove(Object entity) {
        publishEvent(entity, "POST_REMOVE");
    }

    @PostLoad
    public void postLoad(Object entity) {
        publishEvent(entity, "POST_LOAD");
    }

    private void publishEvent(Object entity, String eventType) {
        if (eventPublisher != null) eventPublisher.publishEvent(new PostEvent(entity, eventType));
    }

    public record PostEvent(Object entity, String eventType) { }
}