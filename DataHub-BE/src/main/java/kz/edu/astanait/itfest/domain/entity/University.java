package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import kz.edu.astanait.itfest.domain.enums.UniversityType;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "universities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String shortName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String mission;

    @Column(columnDefinition = "TEXT")
    private String history;

    @Column(columnDefinition = "TEXT")
    private String leadership;

    private Integer foundedYear;

    private String websiteUrl;

    private String city;
    private String region;
    private String country;

    @Enumerated(EnumType.STRING)
    private UniversityType type;

    private String logoUrl;
    private String coverImageUrl;

    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Campus> campuses;
}

