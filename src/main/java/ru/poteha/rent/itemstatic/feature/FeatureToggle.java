package ru.poteha.rent.itemstatic.feature;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;

public interface FeatureToggle extends JpaRepository<Feature, String> {
    @Query("select f.flag from Feature f where f.id = :feature")
    boolean isEnabled(String feature);

    @Query("select f.flag from Feature f where f.id in (:feature, :suffix) order by length(f.id) desc limit 1")
    boolean isEnabled(String feature, String suffix);
}
