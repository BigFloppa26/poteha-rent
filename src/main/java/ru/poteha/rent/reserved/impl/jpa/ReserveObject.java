package ru.poteha.rent.reserved.impl.jpa;

import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;

@Setter
@Getter
@Embeddable
public class ReserveObject {

    @ManyToOne
    private BoatOption option;

    @ManyToOne
    private BoatObject boat;

    private String name;
}
