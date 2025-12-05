package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgramRepository extends JpaRepository<Program, Long> {
    List<Program> findByUniversityId(Long universityId);
}
