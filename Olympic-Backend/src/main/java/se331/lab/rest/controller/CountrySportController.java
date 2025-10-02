package se331.lab.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.rest.dao.CountrySportDao;
import se331.lab.rest.dto.CountryDTO;
import se331.lab.rest.dto.CountrySportDTO;
import se331.lab.rest.entity.Country;
import se331.lab.rest.entity.CountrySport;
import se331.lab.rest.entity.Sport;
import se331.lab.rest.service.CountryService;
import se331.lab.rest.service.CountrySportService;
import se331.lab.rest.util.LabMapper;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CountrySportController {
    private final CountrySportDao countrySportDao;
    private final CountryService countryService;
    private final CountrySportService countrySportService;

    @GetMapping("countrysports")
    public ResponseEntity<?> getCountrySports(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "countryName", required = false) String countryName) {

        System.out.println("perPage" + perPage );
        perPage = (perPage == null) ? Integer.MAX_VALUE : perPage;
        page = (page == null) ? 1 : page;
        System.out.println("perPage" + perPage );

        Page<CountrySport> pageOutput;
        if (countryName == null) {
            pageOutput = countrySportService.getCountrySports(perPage, page);
        } else {
            pageOutput = countrySportService.getCountrySports(countryName, PageRequest.of(page - 1, perPage));
        }

        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.toCountrySportDTOList(pageOutput.getContent()),
                responseHeader,
                HttpStatus.OK
        );
    }

    @GetMapping("countrysports/{id}")
    public ResponseEntity<?> getCountrySport(@PathVariable("id") Long id) {
        CountrySport countrySport = countrySportService.getCountrySport(id);
        if (countrySport != null) {
            return ResponseEntity.ok(LabMapper.INSTANCE.toCountrySportDTO(countrySport));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CountrySport not found");
        }
    }

    @PostMapping("/countrysports")
    public ResponseEntity<?> addCountrySport(@RequestBody CountrySportDTO countrySportDTO) {
        System.out.println("Received Payload: " + countrySportDTO);

        boolean exists = countrySportService.existsByCountryIdAndSportId(
                countrySportDTO.getCountryId(), countrySportDTO.getSportId());

        if (exists) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("❌ This sport is already added to the selected country.");
        }

        // Save the new country sport entry
        CountrySport savedCountrySport = countrySportService.save(countrySportDTO);

        // Immediately update the country's medals and rankings
        CountryDTO updatedCountry = countryService.updateCountryMedals(countrySportDTO.getCountryId());

        return ResponseEntity.status(HttpStatus.CREATED).body(updatedCountry);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSport(@PathVariable Long id) {
        CountrySport sport = countrySportService.getCountrySport(id);
        if (sport == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sport not found");
        }

        // Delete the sport and update medals
        countrySportService.delete(sport);
        countryService.updateCountryMedals(sport.getCountry().getId());

        return ResponseEntity.noContent().build();
    }
}
