package ru.poteha.rent.base.base.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;

@Setter
@Getter
public class BaseModify {

    @Getter
    @Setter
    public static class BaseUpdate {

        @NotBlank
        @Pattern(regexp = "(\\+7|8)[\\s\\-]?\\(?\\d{3}\\)?[\\s\\-]?\\d{3}[\\s\\-]?\\d{2}[\\s\\-]?\\d{2}")
        private String phoneNumber;
        @NotBlank
        private String address;
        @NotBlank
        private String description;
        @NotBlank
        private String name;

        @DecimalMin("-90.0")
        @DecimalMax("90.0")
        private Double latitude;
        @DecimalMin("-180.0")
        @DecimalMax("180.0")
        private Double longitude;

        private WorkHours monday;
        private WorkHours tuesday;
        private WorkHours wednesday;
        private WorkHours thursday;
        private WorkHours friday;
        private WorkHours saturday;
        private WorkHours sunday;
    }
}
