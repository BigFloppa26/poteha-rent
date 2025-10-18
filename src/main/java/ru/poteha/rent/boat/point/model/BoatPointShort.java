package ru.poteha.rent.boat.point.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.SortedSet;
import java.util.UUID;

@Setter
@Getter
public class BoatPointShort {
    private UUID id;
    private String name;
    private boolean enabled;
    private String description;

    private SortedSet<LocalTime> monday;
    private SortedSet<LocalTime> tuesday;
    private SortedSet<LocalTime> wednesday;
    private SortedSet<LocalTime> thursday;
    private SortedSet<LocalTime> friday;
    private SortedSet<LocalTime> saturday;
    private SortedSet<LocalTime> sunday;
}
