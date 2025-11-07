package ru.poteha.rent.reserved.message.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class ReserveMessageShort {
    private UUID id;
    private String message;
    private LocalDateTime created;
    private List<String> attachments;
    private ReserveMessageUserShort user;

    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReserveMessageUserShort {
        private UUID id;
        private boolean me;
        private String firstName;
    }
}
