package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boat.base.impl.jpa.BoatBase;
import ru.poteha.rent.boat.liked.impl.jpa.BoatLiked;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static jakarta.persistence.CascadeType.*;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_OBJECT")
public class BoatObject {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private BoatBase base;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private String description;
    private boolean enabled;
    private String name;

    @OneToMany(cascade = ALL)
    @JoinColumn(name = "BOAT_ID")
    private List<BoatOption> options;

    private BigDecimal weekendPricePerHour;
    private BigDecimal weekdayPricePerHour;

    private BigDecimal weekendPricePerDay;
    private BigDecimal weekdayPricePerDay;

    @OneToMany(mappedBy = "boat")
    private List<BoatLiked> likedBoats;
}
