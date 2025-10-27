package ru.poteha.rent.itemstatic.option;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.poteha.rent.itemstatic.option.impl.jpa.Option;

import java.util.List;

public interface OptionRepository extends JpaRepository<Option, String> {
    @Query("select o from Option o where o.name ilike %:q% order by o.name asc")
    List<Option> searchBy(String q);
}
