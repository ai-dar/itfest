package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import kz.edu.astanait.itfest.domain.enums.ProgramFormat;
import kz.edu.astanait.itfest.domain.enums.ProgramLevel;
import lombok.*;

@Entity
@Table(name = "programs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String code;

    @Enumerated(EnumType.STRING)
    private ProgramLevel level;

    private String field;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer durationYears;

    private String language; 

    @Enumerated(EnumType.STRING)
    private ProgramFormat format;

    private Double tuitionPerYear;

    private String currency; // KZT, USD etc.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    private University university;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
}

