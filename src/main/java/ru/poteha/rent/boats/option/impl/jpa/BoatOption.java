package ru.poteha.rent.boats.option.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_OPTION")
public class BoatOption {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private String description;
    private boolean enabled;
    private String name;

    @ManyToOne
    private Boat boat;
    @ManyToOne
    private Option option;

    private BigDecimal weekendPricePerHour;
    private BigDecimal weekendPricePerDay;

    private BigDecimal weekdayPricePerHour;
    private BigDecimal weekdayPricePerDay;

    private BigDecimal weekendFixPrice;
    private BigDecimal weekdayFixPrice;
}
