package ru.poteha.rent.reserved.reserve.impl.jpa;

import jakarta.persistence.Embeddable;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import ru.poteha.rent.reserved.reserve.model.MarkType;

import java.time.LocalDateTime;

@Getter
@Setter
@Embeddable
public class Mark {

    @CreationTimestamp
    private LocalDateTime created;
    private Double value;
    private String message;
    @Enumerated(EnumType.STRING)
    private MarkType type;

}
