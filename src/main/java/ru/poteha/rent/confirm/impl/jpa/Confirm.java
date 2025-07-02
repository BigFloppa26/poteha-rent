package ru.poteha.rent.confirm.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.poteha.rent.notification.impl.jpa.Notification;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_CONFIRM")
public class Confirm {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID extId;
    private String extType;

    @CreationTimestamp
    private LocalDateTime created;
    @UpdateTimestamp
    private LocalDateTime modified;

    private String url;
    private String code;
    private boolean confirmed;

    @ManyToOne
    private Notification notification;
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> attributes;

}
