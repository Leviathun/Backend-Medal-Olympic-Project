package se331.lab.rest.service;

import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import se331.lab.rest.dao.SportDao;
import se331.lab.rest.entity.Sport;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import se331.lab.rest.dao.SportDao;
import se331.lab.rest.entity.Sport;

@Service
@RequiredArgsConstructor
public class SportServiceImpl implements SportService {

    private final SportDao sportDao;

    @Override
    public Integer getSportSize() {
        return sportDao.getSportSize();
    }

    @Override
    public Page<Sport> getSports(Integer pageSize, Integer page) {
        return sportDao.getSports(pageSize, page);
    }

    @Override
    public Sport getSport(Long id) {
        return sportDao.getSport(id);
    }

    @Override
    public Sport save(Sport sport) {
        return sportDao.save(sport);
    }

    @Override
    public Page<Sport> getSports(String sportName, Pageable pageable) {
        return sportDao.getSports(sportName, pageable);
    }

    @Override
    public List<Sport> getAllSports() {
        return sportDao.getAllSports(); // Return all sports
    }
}
