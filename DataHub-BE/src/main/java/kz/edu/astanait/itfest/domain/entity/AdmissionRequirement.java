package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import kz.edu.astanait.itfest.domain.enums.ProgramLevel;
import lombok.*;

@Entity
@Table(name = "admission_requirements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmissionRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String requirementsText;

    @Column(columnDefinition = "TEXT")
    private String exams;

    private Integer minScore;

    @Enumerated(EnumType.STRING)
    private ProgramLevel level;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    private University university;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id")
    private Program program;
}

