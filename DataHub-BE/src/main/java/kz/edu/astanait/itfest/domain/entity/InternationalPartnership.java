package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import kz.edu.astanait.itfest.domain.enums.PartnershipType;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "international_partnerships")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InternationalPartnership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PartnershipType type;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate activeFrom;
    private LocalDate activeTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    private University university;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_university_id")
    private PartnerUniversity partnerUniversity;
}

