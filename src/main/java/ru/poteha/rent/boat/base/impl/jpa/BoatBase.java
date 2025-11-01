package ru.poteha.rent.boat.base.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_BASE")
public class BoatBase {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private double longitude;
    private double latitude;
    private String address;

    @Embedded
    private WorkHours workHours;

    private String description;
    private boolean enabled;
    private String name;

    @ManyToOne
    private User owner;

}
