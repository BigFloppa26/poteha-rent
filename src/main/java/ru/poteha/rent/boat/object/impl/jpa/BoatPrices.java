package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Embeddable
public class BoatPrices {
    private BigDecimal perHour;
    private BigDecimal perDay;
}
