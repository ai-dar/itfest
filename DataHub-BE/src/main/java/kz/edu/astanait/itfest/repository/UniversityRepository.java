package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.University;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UniversityRepository extends JpaRepository<University, Long> {
    List<University> findByCityIgnoreCase(String city);
    List<University> findByNameContainingIgnoreCase(String name);
}
