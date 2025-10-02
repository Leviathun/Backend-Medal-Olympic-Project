package se331.lab.rest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.lab.rest.entity.CountrySport;

import java.util.List;
import java.util.Optional;

public interface CountrySportRepository extends JpaRepository<CountrySport, Long> {
    Page<CountrySport> findByCountry_NameContainingIgnoreCase(String countryName, Pageable pageable);
    List<CountrySport> findByCountryId(Long countryId);
    boolean existsByCountry_IdAndSport_Id(Long countryId, Long sportId);
    Optional<CountrySport> findByCountryIdAndSportId(Long countryId, Long sportId);
}
