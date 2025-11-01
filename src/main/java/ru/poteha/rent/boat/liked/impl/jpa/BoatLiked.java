package ru.poteha.rent.boat.liked.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import ru.poteha.rent.boat.base.impl.jpa.BoatBase;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_LIKED")
public class BoatLiked {
    @Id
    @GeneratedValue
    private UUID id;
    @CreationTimestamp
    private LocalDateTime created;
    @ManyToOne
    private BoatObject boat;
    @ManyToOne
    private BoatBase base;
    @ManyToOne
    private User user;
}
