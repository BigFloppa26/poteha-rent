package ru.poteha.rent.boats.boat.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class BoatCreate {
    @NotNull
    private UUID baseId;
    @NotBlank
    private String name;
    private boolean enabled;
    private String description;
    private BigDecimal weekendPricePerHour;
    private BigDecimal weekendPricePerDay;
    private BigDecimal weekdayPricePerHour;
    private BigDecimal weekdayPricePerDay;
    @NotEmpty
    private List<BoatOptionCreate> options;

    @Setter
    @Getter
    public static class BoatOptionCreate {
        @NotBlank
        private String name;
        @NotBlank
        private String optionId;
        private boolean enabled;
        private String description;
        private BigDecimal weekendPricePerHour;
        private BigDecimal weekendPricePerDay;
        private BigDecimal weekdayPricePerHour;
        private BigDecimal weekdayPricePerDay;
        private BigDecimal weekendFixPrice;
        private BigDecimal weekdayFixPrice;
    }
}
