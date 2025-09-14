package ru.poteha.rent.boat.object.impl.jpa;

import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

@Setter
@Getter
@Embeddable
public class BoatOption {

    @ManyToOne
    private Option option;

}
