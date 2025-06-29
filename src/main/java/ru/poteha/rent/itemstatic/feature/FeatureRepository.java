package ru.poteha.rent.itemstatic.feature;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;

public interface FeatureRepository extends JpaRepository<Feature, String> {
    @Query("select flag from Feature where id = :id")
    boolean isEnabled(String id);
}
