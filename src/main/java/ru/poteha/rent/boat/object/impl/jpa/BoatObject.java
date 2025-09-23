package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.poteha.rent.user.impl.jpa.User;

import java.math.BigDecimal;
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

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private String description;
    private boolean enabled;
    private String title;

    private BigDecimal pricePerHour;
    private BigDecimal pricePerDay;

    @Embedded
    private WorkHours workHours;

    @ManyToOne
    private User owner;

    @ElementCollection
    @JoinTable(name = "APP_BOAT_OPTION", joinColumns = @JoinColumn(name = "BOAT_ID"))
    private List<BoatOption> options = new ArrayList<>();
}
