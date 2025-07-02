package ru.poteha.rent.notification.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Setter
@Getter
public class NotificationCreate {
    @NotNull
    private NotificationType type;

    private Map<String, Object> attributes;
    @NotBlank
    private String recipient;
    @NotBlank
    private String template;
    private String header;
}
