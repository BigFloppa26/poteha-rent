package ru.poteha.rent.boat.object.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;
import java.util.SortedSet;
import java.util.UUID;

@Setter
@Getter
public class BoatObjectShort {
    private UUID id;
    private String title;
    private String description;
    private List<BoatObjectOptionShort> options;

    private SortedSet<LocalTime> monday;
    private SortedSet<LocalTime> tuesday;
    private SortedSet<LocalTime> wednesday;
    private SortedSet<LocalTime> thursday;
    private SortedSet<LocalTime> friday;
    private SortedSet<LocalTime> saturday;
    private SortedSet<LocalTime> sunday;

    @Setter
    @Getter
    public static class BoatObjectOptionShort {
        private UUID id;
        private String name;
    }
}
