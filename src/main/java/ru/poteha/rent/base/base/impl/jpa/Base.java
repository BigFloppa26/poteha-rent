package ru.poteha.rent.base.base.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.List;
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
    private WorkHours workHours;

    private double longitude;
    private double latitude;
    private String address;

    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<String> photos;
    private String description;
    private boolean enabled;
    private String name;

    @ManyToOne
    private User owner;

    @OneToMany(mappedBy = "base")
    private List<BaseMessage> messages;

    @OneToMany(mappedBy = "base")
    private List<BaseFavorite> favorites;
}
