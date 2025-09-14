package ru.poteha.rent.itemstatic.option;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

import java.util.Optional;
import java.util.UUID;

public interface OptionRepository extends JpaRepository<Option, UUID>, JpaSpecificationExecutor<Option> {
    @Cacheable(cacheNames = "option:id", key = "#id")
    Optional<Option> findOptionById(UUID id);

    boolean existsByName(String name);
}
