package se331.lab.rest.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.lab.rest.entity.Country;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.repository.CountryRepository;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import se331.lab.rest.entity.Country;
import se331.lab.rest.repository.CountryRepository;
import se331.lab.rest.repository.CountrySportRepository;

@Repository
@RequiredArgsConstructor
public class CountryDaoImpl implements CountryDao {

    private final CountrySportRepository countrySportRepository;
    private final CountryRepository countryRepository;

    @Override
    public Integer getCountrySize() {
        return Math.toIntExact(countryRepository.count());
    }

    @Override
    public Page<Country> getCountries(Integer pageSize, Integer page) {
        return countryRepository.findAll(PageRequest.of(page - 1, pageSize));
    }

    @Override
    public Page<Country> getCountries(String name, Pageable pageable) {
        return countryRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public Country getCountry(Long id) {
        return countryRepository.findById(id).orElse(null);
    }

    @Override
    public Country save(Country country) {
        return countryRepository.save(country);
    }

    @Override
    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    @Override
    public List<Country> getCountriesByName(String name) {
        return countryRepository.findByNameContainingIgnoreCase(name);
    }

    // no use
    @Override
    public Country saveCountry(Country country) {
        return countryRepository.save(country);
    }

    // no use
    @Override
    public Optional<Country> findById(Long id) {
        return countryRepository.findById(id);
    }

}
