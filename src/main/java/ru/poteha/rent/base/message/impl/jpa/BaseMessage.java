package ru.poteha.rent.base.message.impl.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.user.impl.jpa.User;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "APP_BASE_MESSAGE")
public class BaseMessage {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Base base;
    @ManyToOne
    private User user;

    private String message;
    private boolean hidden;

    @OneToOne
    private BaseMessage reply;

    @CreationTimestamp
    private LocalDateTime created;
}
