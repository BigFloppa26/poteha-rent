package ru.poteha.rent.itemstatic.option.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class OptionDetail {
    private UUID id;
    private String name;
    private boolean enabled;
}
