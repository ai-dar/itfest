package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.Scholarship;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScholarshipRepository extends JpaRepository<Scholarship, Long> {
    List<Scholarship> findByUniversityId(Long universityId);
    List<Scholarship> findByProgramId(Long programId);
}
