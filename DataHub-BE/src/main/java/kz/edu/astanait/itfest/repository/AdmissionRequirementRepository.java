package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.AdmissionRequirement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionRequirementRepository extends JpaRepository<AdmissionRequirement, Long> {
    List<AdmissionRequirement> findByUniversityId(Long universityId);
    List<AdmissionRequirement> findByProgramId(Long programId);
}
