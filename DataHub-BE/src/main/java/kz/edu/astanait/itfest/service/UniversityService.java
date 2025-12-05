package kz.edu.astanait.itfest.service;

import kz.edu.astanait.itfest.domain.entity.*;
import kz.edu.astanait.itfest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversityService {

    private final UniversityRepository universityRepository;
    private final ProgramRepository programRepository;
    private final AdmissionRequirementRepository requirementRepository;
    private final AdmissionDeadlineRepository deadlineRepository;
    private final ScholarshipRepository scholarshipRepository;
    private final TourRepository tourRepository;
    private final InternationalPartnershipRepository partnershipRepository;

    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    public University getUniversity(Long id) {
        return universityRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("University not found: " + id));
    }

    public List<University> searchByCity(String city) {
        return universityRepository.findByCityIgnoreCase(city);
    }

    public List<University> searchByName(String name) {
        return universityRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Program> getProgramsForUniversity(Long universityId) {
        return programRepository.findByUniversityId(universityId);
    }

    public List<AdmissionRequirement> getAdmissionRequirementsForUniversity(Long universityId) {
        return requirementRepository.findByUniversityId(universityId);
    }

    public List<AdmissionDeadline> getAdmissionDeadlinesForUniversity(Long universityId) {
        return deadlineRepository.findByUniversityId(universityId);
    }

    public List<Scholarship> getScholarshipsForUniversity(Long universityId) {
        return scholarshipRepository.findByUniversityId(universityId);
    }

    public List<Tour> getToursForUniversity(Long universityId) {
        return tourRepository.findByUniversityId(universityId);
    }

    public List<InternationalPartnership> getPartnershipsForUniversity(Long universityId) {
        return partnershipRepository.findByUniversityId(universityId);
    }
}

