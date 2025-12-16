package ru.poteha.rent.context.task;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.poteha.rent.context.task.PostEventListener.PostEvent;

@Component
public class PostEventHandler {
    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT,
            classes = PostEvent.class
    )
    @Async
    public void handlePostCommit(PostEvent event) {
        switch (event.eventType()) {
            case "POST_PERSIST":
                handlePostPersist(event);
                break;
            case "POST_UPDATE":
                handlePostUpdate(event);
                break;
            case "POST_REMOVE":
                handlePostRemove(event);
                break;
            case "POST_LOAD":
                handlePostLoad(event);
                break;
        }
    }

    private void handlePostPersist(PostEvent event) {
        // Логика после сохранения новой сущности
    }

    private void handlePostUpdate(PostEvent event) {
        // Логика после обновления сущности
    }

    private void handlePostRemove(PostEvent event) {
        // Логика после удаления сущности
    }

    private void handlePostLoad(PostEvent event) {
        // Логика после загрузки сущности
    }
}
