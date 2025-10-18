package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

    @ElementCollection
    @JoinTable(name = "APP_BOAT_OPTION", joinColumns = @JoinColumn(name = "BOAT_ID"))
    private List<BoatOption> options = new ArrayList<>();

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "perHour", column = @Column(name = "WEEKEND_PRICE_PER_HOUR")),
            @AttributeOverride(name = "perDay", column = @Column(name = "WEEKEND_PRICE_PER_DAY"))
    })
    private BoatPrices weekendPrice;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "perHour", column = @Column(name = "WEEKDAY_PRICE_PER_HOUR")),
            @AttributeOverride(name = "perDay", column = @Column(name = "WEEKDAY_PRICE_PER_DAY"))
    })
    private BoatPrices weekdayPrice;
}
