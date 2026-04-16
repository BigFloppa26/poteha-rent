package ru.poteha.rent.base.base.impl.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Setter
@Getter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class WorkHours {

    private LocalTime startTime;
    private LocalTime endTime;

}