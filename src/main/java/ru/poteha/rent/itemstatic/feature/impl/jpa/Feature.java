package ru.poteha.rent.itemstatic.feature.impl.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "APP_FEATURE")
public class Feature {
    @Id
    private String id;
    private boolean flag;
    private boolean required;
}
