package ru.poteha.rent.base.base.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;

import java.util.List;

@Setter
@Getter
public class BaseCreate {
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    private boolean enabled;
    private String description;
    private List<String> photos;
    @NotNull
    private double longitude;
    @NotNull
    private double latitude;

    private WorkHours monday;
    private WorkHours tuesday;
    private WorkHours wednesday;
    private WorkHours thursday;
    private WorkHours friday;
    private WorkHours saturday;
    private WorkHours sunday;
}
