package ru.poteha.rent.boats.boat.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class BoatDetail {
    private UUID id;
    private LocalDateTime created;
    private LocalDateTime modified;

    private List<String> photos;
    private String description;
    private boolean enabled;
    private String name;

}
