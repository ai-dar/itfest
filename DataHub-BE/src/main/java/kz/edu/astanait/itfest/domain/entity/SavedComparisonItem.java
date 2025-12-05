package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "saved_comparison_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavedComparisonItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    private University university;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id")
    private Program program;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comparison_id")
    private SavedComparison comparison;
}

