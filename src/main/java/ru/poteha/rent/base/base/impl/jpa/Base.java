package ru.poteha.rent.base.base.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.geolatte.geom.G2D;
import org.geolatte.geom.Point;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.EmbeddedColumnNaming;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BASE")
public class Base {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    @Embedded
    @EmbeddedColumnNaming("MONDAY_%s")
    private WorkHours monday;
    @Embedded
    @EmbeddedColumnNaming("TUESDAY_%s")
    private WorkHours tuesday;
    @Embedded
    @EmbeddedColumnNaming("WEDNESDAY_%s")
    private WorkHours wednesday;
    @Embedded
    @EmbeddedColumnNaming("THURSDAY_%s")
    private WorkHours thursday;
    @Embedded
    @EmbeddedColumnNaming("FRIDAY_%s")
    private WorkHours friday;
    @Embedded
    @EmbeddedColumnNaming("SATURDAY_%s")
    private WorkHours saturday;
    @Embedded
    @EmbeddedColumnNaming("SUNDAY_%s")
    private WorkHours sunday;

    @JdbcTypeCode(SqlTypes.GEOMETRY)
    private Point<G2D> point;
    private String address;
    private String phoneNumber;

    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<String> photos;
    private String description;
    private boolean enabled;
    private String name;

    @ManyToOne
    private User owner;

    @OneToMany(mappedBy = "base")
    private Set<BaseMessage> messages;

    @OneToMany(mappedBy = "base")
    private Set<BaseFavorite> favorites;

    @Embedded
    @EmbeddedColumnNaming("RATING_%s")
    private Rating rating;
}