package ru.poteha.rent.boat.base.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.SortedSet;

@Setter
@Getter
public class BoatBaseCreate {
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    private boolean enabled;
    private String description;
    @NotNull
    private double longitude;
    @NotNull
    private double latitude;

    private SortedSet<LocalTime> monday;
    private SortedSet<LocalTime> tuesday;
    private SortedSet<LocalTime> wednesday;
    private SortedSet<LocalTime> thursday;
    private SortedSet<LocalTime> friday;
    private SortedSet<LocalTime> saturday;
    private SortedSet<LocalTime> sunday;
}
