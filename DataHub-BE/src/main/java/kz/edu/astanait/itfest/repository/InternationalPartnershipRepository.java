package kz.edu.astanait.itfest.repository;

import kz.edu.astanait.itfest.domain.entity.InternationalPartnership;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InternationalPartnershipRepository extends JpaRepository<InternationalPartnership, Long> {
    List<InternationalPartnership> findByUniversityId(Long universityId);
}
