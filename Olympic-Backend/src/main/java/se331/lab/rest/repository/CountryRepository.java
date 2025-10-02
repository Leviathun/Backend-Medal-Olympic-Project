package se331.lab.rest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.lab.rest.entity.Country;

import java.util.List;

public interface CountryRepository extends JpaRepository<Country, Long> {

    List<Country> findAll();

    // Search countries by name with pagination
    Page<Country> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Search countries by name without pagination
    List<Country> findByNameContainingIgnoreCase(String name);
}

