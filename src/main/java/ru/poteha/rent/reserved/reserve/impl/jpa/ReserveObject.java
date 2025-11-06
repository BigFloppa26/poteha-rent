package ru.poteha.rent.reserved.reserve.impl.jpa;

import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;

@Setter
@Getter
@Embeddable
public class ReserveObject {

    @ManyToOne
    private Boat boat;
    @ManyToOne
    private BoatOption option;

    private String name;
}
