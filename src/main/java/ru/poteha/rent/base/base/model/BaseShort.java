package ru.poteha.rent.base.base.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BaseShort {
    private UUID id;
    private double latitude;
    private double longitude;
}
