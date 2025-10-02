package se331.lab.rest.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.repository.CountrySportRepository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CountrySportDaoImpl implements CountrySportDao {
    private final CountrySportRepository countrySportRepository;

    @Override
    public Integer getCountrySportSize() {
        return Math.toIntExact(countrySportRepository.count());
    }

    @Override
    public Page<CountrySport> getCountrySports(Integer pageSize, Integer page) {
        return countrySportRepository.findAll(PageRequest.of(page - 1, pageSize));
    }

    @Override
    public CountrySport getCountrySport(Long id) {
        return countrySportRepository.findById(id).orElse(null);
    }

    @Override
    public CountrySport save(CountrySport countrySport) {
        return countrySportRepository.save(countrySport);
    }

    @Override
    public Page<CountrySport> getCountrySports(String countryName, Pageable pageable) {
        return countrySportRepository.findByCountry_NameContainingIgnoreCase(countryName, pageable);
    }

    @Override
    public List<CountrySport> getCountrySportsByCountryId(Long countryId) {
        return countrySportRepository.findByCountryId(countryId);
    }

    @Override
    public void deleteById(Long id) {
        countrySportRepository.deleteById(id);
    }

    @Override
    public void delete(CountrySport countrySport) {
        countrySportRepository.delete(countrySport);
    }

    @Override
    public boolean existsByCountryIdAndSportId(Long countryId, Long sportId) {
        return countrySportRepository.existsByCountry_IdAndSport_Id(countryId, sportId);
    }
}
