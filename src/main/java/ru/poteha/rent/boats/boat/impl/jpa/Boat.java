package ru.poteha.rent.boats.boat.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.boats.favorite.impl.jpa.BoatFavorite;
import ru.poteha.rent.boats.message.impl.jpa.BoatMessage;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static jakarta.persistence.CascadeType.ALL;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT")
public class Boat {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<String> photos;
    private String description;
    private boolean enabled;
    private String name;

    @ManyToOne
    private Base base;

    @OneToMany(cascade = ALL)
    @JoinColumn(name = "BOAT_ID")
    private List<BoatOption> options;

    @OneToMany(mappedBy = "boat")
    private List<BoatMessage> messages;

    @OneToMany(mappedBy = "boat")
    private List<BoatFavorite> favorites;

    private BigDecimal weekendPricePerHour;
    private BigDecimal weekendPricePerDay;

    private BigDecimal weekdayPricePerHour;
    private BigDecimal weekdayPricePerDay;
}
