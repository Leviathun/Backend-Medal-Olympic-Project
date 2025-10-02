package se331.lab.rest.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se331.lab.rest.dao.CountryDao;
import se331.lab.rest.dao.CountrySportDao;
import se331.lab.rest.dto.CountryDTO;
import se331.lab.rest.entity.Country;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.util.LabMapper;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryDao countryDao;
    private final CountrySportDao countrySportDao;

    @Override
    public Integer getCountrySize() {
        return countryDao.getCountrySize();
    }

    @Override
    public Page<Country> getCountries(Integer pageSize, Integer page) {
        return countryDao.getCountries(pageSize, page);
    }

    @Override
    public Page<Country> getCountries(String name, Pageable pageable) {
        return countryDao.getCountries(name, pageable);
    }

    @Override
    public Country getCountry(Long id) {
        return countryDao.getCountry(id);
    }

    @Override
    @Transactional
    public Country save(Country country) {
        // Perform any logic before saving, such as validations or relationships setup
        return countryDao.save(country);
    }

    @Override
    @Transactional
    public CountryDTO updateCountryMedals(Long countryId) {
        // Find the country by ID
        Country country = countryDao.getCountry(countryId);

        if (country == null) {
            throw new NoSuchElementException("Country not found with id: " + countryId);
        }

        // Sum up medals from all related sports
        int totalGold = country.getCountrySports().stream().mapToInt(CountrySport::getGold).sum();
        int totalSilver = country.getCountrySports().stream().mapToInt(CountrySport::getSilver).sum();
        int totalBronze = country.getCountrySports().stream().mapToInt(CountrySport::getBronze).sum();

        // Update the country's medal counts
        country.setGold(totalGold);
        country.setSilver(totalSilver);
        country.setBronze(totalBronze);
        country.setTotalMedals(totalGold + totalSilver + totalBronze);

        // Save the updated country
        countryDao.save(country);

        // Update country rankings
        updateCountryRankings();

        // Use LabMapper to convert the entity to DTO
        return LabMapper.INSTANCE.toCountryDTO(country);
    }

    @Override
    public void updateCountryRankings() {
        // Fetch all countries and sort by totalMedals DESC, and ID ASC for tiebreaker
        List<Country> countries = countryDao.getAllCountries()
                .stream()
                .sorted(Comparator.comparing(Country::getTotalMedals).reversed()
                        .thenComparing(Country::getId)) // Break ties by ID (or date added)
                .collect(Collectors.toList());

        // Assign ranks based on the sorted order
        for (int i = 0; i < countries.size(); i++) {
            countries.get(i).setRanking(i + 1); // Rank starts from 1
            countryDao.save(countries.get(i));  // Save updated rank
        }
    }

    @Override
    public List<Country> getAllCountriesSorted(String sortBy, String order) {
        List<Country> countries = countryDao.getAllCountries();
        Comparator<Country> comparator;

        switch (sortBy) {
            case "totalMedals":
                comparator = Comparator.comparing(Country::getTotalMedals);
                break;
            case "ranking":
                comparator = Comparator.comparing(Country::getRanking);
                break;
            case "name":
                comparator = Comparator.comparing(Country::getName, String.CASE_INSENSITIVE_ORDER);
                break;
            default:
                comparator = Comparator.comparing(Country::getId); // Default by ID
        }

        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        return countries.stream().sorted(comparator).collect(Collectors.toList());
    }

    @Override
    public List<Country> getCountriesByNameSorted(String name, String sortBy, String order) {
        List<Country> countries = countryDao.getCountriesByName(name);
        return countries.stream()
                .sorted(getCountryComparator(sortBy, order))
                .collect(Collectors.toList());
    }

    private Comparator<Country> getCountryComparator(String sortBy, String order) {
        Comparator<Country> comparator;

        switch (sortBy) {
            case "totalMedals":
                comparator = Comparator.comparing(Country::getTotalMedals);
                break;
            case "ranking":
                comparator = Comparator.comparing(Country::getRanking);
                break;
            default:
                comparator = Comparator.comparing(Country::getId); // Default by ID
        }

        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        return comparator;
    }

}
