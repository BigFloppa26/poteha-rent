package ru.poteha.rent.reserved.message.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_RESERVE_MESSAGE")
public class ReserveMessage {

    @Id
    @GeneratedValue
    private UUID id;

    @CreationTimestamp
    private LocalDateTime created;
    @ManyToOne
    private Reserve reserve;
    @ManyToOne
    private User user;

    private String message;
    @JdbcTypeCode(SqlTypes.ARRAY)
    private List<String> attachments;
}
