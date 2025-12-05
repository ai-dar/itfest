package kz.edu.astanait.itfest.service;

import kz.edu.astanait.itfest.domain.entity.*;
import kz.edu.astanait.itfest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgramService {

    private final ProgramRepository programRepository;

    public Program getProgram(Long id) {
        return programRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Program not found: " + id));
    }

    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }
}
