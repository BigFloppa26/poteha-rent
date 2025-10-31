package ru.poteha.rent.reserved.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;
import ru.poteha.rent.reserved.model.ReserveStatus;
import ru.poteha.rent.user.impl.jpa.User;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_RESERVE")
public class Reserve {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private LocalDateTime startReserve;
    private LocalDateTime endReserve;

    @Enumerated(EnumType.STRING)
    private ReserveStatus status;

    @ManyToOne
    private BoatPoint point;
    @ManyToOne
    private User renter;

    @ElementCollection
    @JoinTable(name = "APP_RESERVE_OBJECT")
    private List<ReserveObject> objects = new ArrayList<>();
}
