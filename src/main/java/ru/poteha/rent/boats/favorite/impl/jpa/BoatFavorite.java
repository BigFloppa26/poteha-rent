package ru.poteha.rent.boats.favorite.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BOAT_FAVORITE")
public class BoatFavorite {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Boat boat;
    @ManyToOne
    private User user;

    @CreationTimestamp
    private LocalDateTime created;
}
