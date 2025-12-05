package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exchange_programs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExchangeProgram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String targetLevels;

    @Column(columnDefinition = "TEXT")
    private String requirements;

    private String link;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    private University university;
}

