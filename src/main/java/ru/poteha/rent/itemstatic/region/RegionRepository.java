package ru.poteha.rent.itemstatic.region;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.itemstatic.region.impl.jpa.Region;

import java.util.UUID;

public interface RegionRepository extends JpaRepository<Region, UUID> {

    Region findByName(String name);
}