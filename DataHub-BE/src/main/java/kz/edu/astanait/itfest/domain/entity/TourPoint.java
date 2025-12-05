package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tour_points")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TourPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer orderIndex;

    private String mediaUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_id")
    private Tour tour;
}

