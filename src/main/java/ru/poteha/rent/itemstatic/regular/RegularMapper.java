package ru.poteha.rent.itemstatic.regular;

import ru.poteha.rent.itemstatic.regular.impl.jpa.Regular;
import ru.poteha.rent.itemstatic.regular.model.RegularShort;

public interface RegularMapper {
    RegularShort toShort(Regular regular);
}
