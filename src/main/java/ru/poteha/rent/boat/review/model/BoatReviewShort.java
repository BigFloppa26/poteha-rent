package ru.poteha.rent.boat.review.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class BoatReviewShort {
    private String message;

    private LocalDateTime created;
}
