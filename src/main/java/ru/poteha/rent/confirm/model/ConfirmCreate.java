package ru.poteha.rent.confirm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;
import ru.poteha.rent.notification.model.NotificationType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Setter
@Getter
@RequiredArgsConstructor
public class ConfirmCreate {
    @URL
    private final String url;
    @NotBlank
    private final UUID extId;
    @NotNull
    private final NotificationType type;

    private Map<String, Object> attributes;
    private String recipient;
    private String template;
    private String header;

    public void addAttribute(String key, Object value) {
        if (attributes == null) {
            attributes = new HashMap<>();
        }
        attributes.put(key, value);
    }
}
