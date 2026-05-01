package ru.poteha.rent.reserved.reserve.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReserveModify {

    @Getter
    @Setter
    public static class ReserveEvaluate {
        @NotNull
        @Min(1)
        @Max(5)
        private Double value;
        private String message;
    }

}