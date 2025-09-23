package ru.poteha.rent.reserved.impl.jpa;

import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;


@Setter
@Getter
@Embeddable
public class ReserveBoat {

    @ManyToOne
    private BoatObject boat;
}
