package ru.poteha.rent.notification.port.redis;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.context.redis.annotation.RedisSubscriber;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationSubscriber {

    @RedisSubscriber(pattern = "notify:*")
    public void notificationSubscribe(String channel, Object message) {
        log.info(channel + ": " + message);
    }

}
