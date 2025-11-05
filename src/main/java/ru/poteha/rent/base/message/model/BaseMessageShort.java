package ru.poteha.rent.base.message.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class BaseMessageShort {
    private UUID id;
    private UUID baseId;
    private String message;
    private BaseMessageUser user;
    private LocalDateTime created;
    private BaseMessageReply reply;

    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BaseMessageUser {
        private String firstName;
        private UUID id;
    }

    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BaseMessageReply {
        private LocalDateTime created;
        private String message;
    }
}
