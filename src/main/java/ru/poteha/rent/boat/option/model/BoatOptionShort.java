package ru.poteha.rent.boat.option.model;

import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.itemstatic.option.model.OptionShort;

import java.util.UUID;

@Setter
@Getter
public class BoatOptionShort {
    private UUID id;
    private OptionShort option;
}
