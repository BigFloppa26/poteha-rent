package ru.poteha.rent.base.base.model;

import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BaseModify {

    @Getter
    @Setter
    public static class BaseUpdate {
        @Pattern(regexp = "(\\+7|8)[\\s\\-]?\\(?\\d{3}\\)?[\\s\\-]?\\d{3}[\\s\\-]?\\d{2}[\\s\\-]?\\d{2}")
        private String phoneNumber;
    }
}
