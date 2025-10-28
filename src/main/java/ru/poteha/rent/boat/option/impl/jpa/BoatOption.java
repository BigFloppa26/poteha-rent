package ru.poteha.rent.boat.option.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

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

    @ManyToOne
    private BoatObject boat;
    @ManyToOne
    private Option option;

    private String name;
}
