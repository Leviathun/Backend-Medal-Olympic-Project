package se331.lab.rest.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.lab.rest.entity.Sport;
import se331.lab.rest.repository.SportRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SportDaoImpl implements SportDao {

    private final SportRepository sportRepository;

    @Override
    public Integer getSportSize() {
        return Math.toIntExact(sportRepository.count());
    }

    @Override
    public Page<Sport> getSports(Integer pageSize, Integer page) {
        return sportRepository.findAll(PageRequest.of(page - 1, pageSize));
    }

    @Override
    public Sport getSport(Long id) {
        return sportRepository.findById(id).orElse(null);
    }

    @Override
    public Sport save(Sport sport) {
        return sportRepository.save(sport);
    }

    @Override
    public Page<Sport> getSports(String sportName, Pageable pageable) {
        return sportRepository.findBySportNameContainingIgnoreCase(sportName, pageable);
    }

    @Override
    public List<Sport> getAllSports() {
        return sportRepository.findAll();  // Retrieve all sports
    }
}