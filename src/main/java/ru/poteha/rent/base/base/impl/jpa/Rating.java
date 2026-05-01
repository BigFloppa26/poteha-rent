package ru.poteha.rent.base.base.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Embeddable
public class Rating {

    private LocalDateTime updated;
    private Double value;
    private long countMark;

}
