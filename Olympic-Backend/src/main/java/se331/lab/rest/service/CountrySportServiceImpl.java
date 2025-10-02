package se331.lab.rest.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se331.lab.rest.dao.CountrySportDao;
import se331.lab.rest.dto.CountrySportDTO;
import se331.lab.rest.entity.Country;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.entity.Sport;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountrySportServiceImpl implements CountrySportService {

    private final CountrySportDao countrySportDao;

    @Override
    public Integer getCountrySportSize() {
        return countrySportDao.getCountrySportSize();
    }

    @Override
    public Page<CountrySport> getCountrySports(Integer pageSize, Integer page) {
        return countrySportDao.getCountrySports(pageSize, page);
    }

    @Override
    public CountrySport getCountrySport(Long id) {
        return countrySportDao.getCountrySport(id);
    }

    @Override
    public CountrySport save(CountrySport countrySport) {
        return countrySportDao.save(countrySport);
    }

    @Override
    public Page<CountrySport> getCountrySports(String countryName, Pageable pageable) {
        return countrySportDao.getCountrySports(countryName, pageable);
    }

    @Override
    public void delete(CountrySport countrySport) {
        countrySportDao.delete(countrySport);
    }

    @Override
    public CountrySport save(CountrySportDTO countrySportDTO) {
        // Create a new CountrySport entity from the DTO
        CountrySport newCountrySport = CountrySport.builder()
                .country(Country.builder().id(countrySportDTO.getCountryId()).build())
                .sport(Sport.builder().id(countrySportDTO.getSportId()).build())
                .gold(countrySportDTO.getGold())
                .silver(countrySportDTO.getSilver())
                .bronze(countrySportDTO.getBronze())
                .build();

        return countrySportDao.save(newCountrySport);
    }


    @Override
    public boolean existsByCountryIdAndSportId(Long countryId, Long sportId) {
        return countrySportDao.existsByCountryIdAndSportId(countryId, sportId);
    }

    @Override
    public List<CountrySport> getCountrySportsByCountryId(Long countryId) {
        return countrySportDao.getCountrySportsByCountryId(countryId);
    }
}
