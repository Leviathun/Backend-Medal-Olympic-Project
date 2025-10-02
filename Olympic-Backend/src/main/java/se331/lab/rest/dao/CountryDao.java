package se331.lab.rest.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.rest.entity.Country;

import java.util.List;
import java.util.Optional;

public interface CountryDao {
    Integer getCountrySize();
    Page<Country> getCountries(Integer pageSize, Integer page);
    Page<Country> getCountries(String name, Pageable pageable);

    Country getCountry(Long id);
    Country save(Country country);

    List<Country> getAllCountries(); // Fetch all countries
    List<Country> getCountriesByName(String name); // Fetch countries by name without pagination

    Country saveCountry(Country country);
    Optional<Country> findById(Long id);

}
