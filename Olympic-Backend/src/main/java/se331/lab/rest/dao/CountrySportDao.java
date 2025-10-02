package se331.lab.rest.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.rest.entity.CountrySport;

import java.util.List;
import java.util.Optional;

public interface CountrySportDao {
    Integer getCountrySportSize();
    Page<CountrySport> getCountrySports(Integer pageSize, Integer page);
    CountrySport getCountrySport(Long id);
    CountrySport save(CountrySport countrySport);
    Page<CountrySport> getCountrySports(String countryName, Pageable pageable);



    List<CountrySport> getCountrySportsByCountryId(Long countryId);
    //Optional<CountrySport> findByCountryIdAndSportId(Long countryId, Long sportId);

    void deleteById(Long id);
    void delete(CountrySport countrySport);
    boolean existsByCountryIdAndSportId(Long countryId, Long sportId);
}
