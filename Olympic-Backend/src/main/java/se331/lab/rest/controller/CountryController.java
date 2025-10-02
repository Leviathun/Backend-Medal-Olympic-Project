package se331.lab.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.rest.dto.CountryDTO;
import se331.lab.rest.entity.Country;
import se331.lab.rest.service.CountryService;
import se331.lab.rest.util.LabMapper;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CountryController {
    final CountryService countryService;

    // Fetch countries with optional name search, pagination, and sorted by rank
    @GetMapping("countries")
    public ResponseEntity<?> getCountryLists(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "sortBy", required = false, defaultValue = "ranking") String sortBy,
            @RequestParam(value = "order", required = false, defaultValue = "asc") String order) {

        perPage = (perPage == null) ? Integer.MAX_VALUE : perPage;
        page = (page == null) ? 1 : page;

        Page<Country> pageOutput;

        if (name == null) {
            List<Country> sortedCountries = countryService.getAllCountriesSorted(sortBy, order);
            pageOutput = toPage(sortedCountries, PageRequest.of(page - 1, perPage));
        } else {
            List<Country> filteredCountries = countryService.getCountriesByNameSorted(name, sortBy, order);
            pageOutput = toPage(filteredCountries, PageRequest.of(page - 1, perPage));
        }

        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("X-Total-Count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.toCountryDTOList(pageOutput.getContent()),
                responseHeader,
                HttpStatus.OK
        );
    }

    // Helper method to convert List to Page
    private Page<Country> toPage(List<Country> list, Pageable pageable) {
        int start = Math.min((int) pageable.getOffset(), list.size());
        int end = Math.min((start + pageable.getPageSize()), list.size());
        return new PageImpl<>(list.subList(start, end), pageable, list.size());
    }

    // Fetch a specific country by its ID
    @GetMapping("/countries/{id}")
    public ResponseEntity<?> getCountry(@PathVariable("id") Long id) {
        Country output = countryService.getCountry(id);
        if (output != null) {
            return ResponseEntity.ok(LabMapper.INSTANCE.toCountryDTO(output));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The given id is not found");
        }
    }

    // Add a new country
    @PostMapping("countries")
    public ResponseEntity<?> addCountry(@RequestBody Country country) {
        Country savedCountry = countryService.save(country);

        // Update rankings after adding the new country
        countryService.updateCountryRankings();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(LabMapper.INSTANCE.toCountryDTO(savedCountry));
    }

    // Update-rankings
    @PostMapping("/countries/update-rankings")
    public ResponseEntity<?> updateRankings() {
        countryService.updateCountryRankings(); // Call the service method
        return ResponseEntity.ok("Rankings updated successfully.");
    }

}
