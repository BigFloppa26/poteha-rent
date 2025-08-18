package ru.poteha.rent.itemstatic.feature;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.poteha.rent.itemstatic.feature.impl.jpa.Feature;

import java.util.UUID;

public interface FeatureToggle extends JpaRepository<Feature, UUID> {

    @Query("select flag from Feature where key in (:id) order by length(key) desc limit 1")
    boolean isEnabled(String... id);

    @Query("select flag from Feature where key = :id")
    boolean isEnabled(String id);
}
