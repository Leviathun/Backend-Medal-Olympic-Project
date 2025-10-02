package se331.lab.rest.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab.rest.entity.Sport;

import java.util.List;
import java.util.Optional;

public interface SportService {
    Integer getSportSize();
    Page<Sport> getSports(Integer pageSize, Integer page);
    Sport getSport(Long id);
    Sport save(Sport sport);
    Page<Sport> getSports(String sportName, Pageable pageable);
    List<Sport> getAllSports();
}