package ru.poteha.rent.itemstatic.regular;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.itemstatic.regular.impl.jpa.Regular;

public interface RegularRepository extends JpaRepository<Regular, String> {
}
