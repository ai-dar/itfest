package kz.edu.astanait.itfest.controller;

import kz.edu.astanait.itfest.domain.entity.*;
import kz.edu.astanait.itfest.service.UniversityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/uni")
@RequiredArgsConstructor
@CrossOrigin
public class UniversityController {

    private final UniversityService universityService;

    @GetMapping
    public List<University> getAllUniversities(
        @RequestParam(required = false) String city,
        @RequestParam(required = false) String name
    ) {
        if (city != null && !city.isBlank()) {
            return universityService.searchByCity(city);
        }
        if (name != null && !name.isBlank()) {
            return universityService.searchByName(name);
        }
        return universityService.getAllUniversities();
    }

    @GetMapping("/{id}")
    public University getUniversity(@PathVariable Long id) {
        return universityService.getUniversity(id);
    }

    @GetMapping("/{id}/programs")
    public List<Program> getPrograms(@PathVariable Long id) {
        return universityService.getProgramsForUniversity(id);
    }

    @GetMapping("/{id}/admission/requirements")
    public List<AdmissionRequirement> getAdmissionRequirements(@PathVariable Long id) {
        return universityService.getAdmissionRequirementsForUniversity(id);
    }

    @GetMapping("/{id}/admission/deadlines")
    public List<AdmissionDeadline> getAdmissionDeadlines(@PathVariable Long id) {
        return universityService.getAdmissionDeadlinesForUniversity(id);
    }

    @GetMapping("/{id}/scholarships")
    public List<Scholarship> getScholarships(@PathVariable Long id) {
        return universityService.getScholarshipsForUniversity(id);
    }

    @GetMapping("/{id}/tours")
    public List<Tour> getTours(@PathVariable Long id) {
        return universityService.getToursForUniversity(id);
    }

    @GetMapping("/{id}/partnerships")
    public List<InternationalPartnership> getPartnerships(@PathVariable Long id) {
        return universityService.getPartnershipsForUniversity(id);
    }
}
