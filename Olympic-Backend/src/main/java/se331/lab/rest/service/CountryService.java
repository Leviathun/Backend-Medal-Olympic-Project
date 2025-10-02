package se331.lab.rest.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.rest.entity.Country;
import se331.lab.rest.dto.CountryDTO;

import java.util.List;
import java.util.Optional;

public interface CountryService {
    Integer getCountrySize();
    Page<Country> getCountries(Integer pageSize, Integer page);
    Page<Country> getCountries(String name, Pageable pageable);

    Country getCountry(Long id);
    Country save(Country country);

    CountryDTO updateCountryMedals(Long countryId);
    void updateCountryRankings();

    List<Country> getAllCountriesSorted(String sortBy, String order);
    List<Country> getCountriesByNameSorted(String name, String sortBy, String order);





}
