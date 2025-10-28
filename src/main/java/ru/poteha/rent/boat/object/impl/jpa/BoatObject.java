package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_OBJECT")
public class BoatObject {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private BoatPoint point;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private String description;
    private boolean enabled;
    private String name;

    @OneToMany(
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JoinColumn(name = "BOAT_ID")
    private List<BoatOption> options;

    private BigDecimal weekendPricePerHour;
    private BigDecimal weekdayPricePerHour;

    private BigDecimal weekendPricePerDay;
    private BigDecimal weekdayPricePerDay;
}
