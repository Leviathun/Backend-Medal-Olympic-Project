package se331.lab.rest.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.rest.dto.CountrySportDTO;
import se331.lab.rest.entity.CountrySport;

import java.util.List;

public interface CountrySportService {
    Integer getCountrySportSize();
    Page<CountrySport> getCountrySports(Integer pageSize, Integer page);
    CountrySport getCountrySport(Long id);
    CountrySport save(CountrySport countrySport);
    CountrySport save(CountrySportDTO countrySportDTO);
    Page<CountrySport> getCountrySports(String countryName, Pageable pageable);
    void delete(CountrySport countrySport);
    boolean existsByCountryIdAndSportId(Long countryId, Long sportId);
    List<CountrySport> getCountrySportsByCountryId(Long countryId);
}
