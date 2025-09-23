package ru.poteha.rent.reserved.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.reserved.model.ReserveStatus;
import ru.poteha.rent.user.impl.jpa.User;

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
    private User renter;

    @ManyToOne
    private User owner;

    @ElementCollection
    @JoinTable(name = "APP_RESERVE_BOAT")
    private List<ReserveBoat> boats = new ArrayList<>();

    @ElementCollection
    @JoinTable(name = "APP_RESERVE_OPTION")
    private List<ReserveOption> options = new ArrayList<>();
}
