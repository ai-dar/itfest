package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.AdmissionDeadline;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionDeadlineRepository extends JpaRepository<AdmissionDeadline, Long> {
    List<AdmissionDeadline> findByUniversityId(Long universityId);
    List<AdmissionDeadline> findByProgramId(Long programId);
}
