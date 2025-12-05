package kz.edu.astanait.itfest.controller;

import kz.edu.astanait.itfest.domain.entity.*;
import kz.edu.astanait.itfest.repository.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compare")
@RequiredArgsConstructor
public class ComparisonController {

    private final UniversityRepository universityRepository;
    private final ProgramRepository programRepository;

    @PostMapping("/preview")
    public ComparisonResponse preview(@RequestBody ComparisonRequest request) {
        List<University> universities = universityRepository.findAllById(request.getUniversityIds());
        List<Program> programs = programRepository.findAllById(request.getProgramIds());

        ComparisonResponse response = new ComparisonResponse();
        response.setUniversities(universities);
        response.setPrograms(programs);
        return response;
    }

    @Data
    public static class ComparisonRequest {
        private List<Long> universityIds;
        private List<Long> programIds;
    }

    @Data
    public static class ComparisonResponse {
        private List<University> universities;
        private List<Program> programs;
    }
}

