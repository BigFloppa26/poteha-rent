package ru.poteha.rent.itemstatic.regular.impl.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "APP_REGULAR")
public class Regular {
    @Id
    private String id;
    private String value;
}
