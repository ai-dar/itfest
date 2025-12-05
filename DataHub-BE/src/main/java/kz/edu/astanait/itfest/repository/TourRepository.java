package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Long> {
    List<Tour> findByUniversityId(Long universityId);
}
