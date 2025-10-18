package ru.poteha.rent.boat.point.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.SortedSet;

@Setter
@Getter
public class BoatPointCreate {
    @NotBlank
    private String name;
    private String description;

    private SortedSet<LocalTime> monday;
    private SortedSet<LocalTime> tuesday;
    private SortedSet<LocalTime> wednesday;
    private SortedSet<LocalTime> thursday;
    private SortedSet<LocalTime> friday;
    private SortedSet<LocalTime> saturday;
    private SortedSet<LocalTime> sunday;
}
