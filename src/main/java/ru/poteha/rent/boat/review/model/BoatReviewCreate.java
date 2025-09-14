package ru.poteha.rent.boat.review.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BoatReviewCreate {
    @NotBlank
    private String message;
}
