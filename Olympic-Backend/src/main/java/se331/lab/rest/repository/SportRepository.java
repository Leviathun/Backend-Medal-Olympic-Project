package se331.lab.rest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.lab.rest.entity.Sport;

public interface SportRepository extends JpaRepository<Sport, Long> {
    Page<Sport> findBySportNameContainingIgnoreCase(String sportName, Pageable pageable);
}