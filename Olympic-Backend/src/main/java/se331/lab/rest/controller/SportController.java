package se331.lab.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.rest.entity.Sport;
import se331.lab.rest.service.SportService;
import se331.lab.rest.util.LabMapper;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SportController {

    private final SportService sportService;

    @GetMapping("sports")
    public ResponseEntity<?> getSports(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "sportName", required = false) String sportName) {

        // If no pagination parameters are provided, return all sports
        if (perPage == null && page == null) {
            List<Sport> allSports = sportService.getAllSports(); // New service method
            return new ResponseEntity<>(
                    LabMapper.INSTANCE.toSportDTOList(allSports),
                    HttpStatus.OK
            );
        }
        // Apply default pagination logic if parameters are provided
        System.out.println("perPage " + perPage );
        perPage = (perPage == null) ? Integer.MAX_VALUE : perPage;
        page = (page == null) ? 1 : page;
        System.out.println("perPage " + perPage );

        Page<Sport> pageOutput;
        if (sportName == null) {
            pageOutput = sportService.getSports(perPage, page-1);
        } else {
            pageOutput = sportService.getSports(sportName, PageRequest.of(page - 1, perPage));
        }

        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.toSportDTOList(pageOutput.getContent()),
                responseHeader,
                HttpStatus.OK
        );
    }

    @GetMapping("sports/{id}")
    public ResponseEntity<?> getSport(@PathVariable("id") Long id) {
        Sport sport = sportService.getSport(id);
        if (sport != null) {
            return ResponseEntity.ok(LabMapper.INSTANCE.toSportDTO(sport));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sport not found");
        }
    }

    @PostMapping("sports")
    public ResponseEntity<?> addSport(@RequestBody Sport sport) {
        Sport savedSport = sportService.save(sport);
        return ResponseEntity.ok(LabMapper.INSTANCE.toSportDTO(savedSport));
    }
}