package kz.edu.astanait.itfest.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "partner_universities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartnerUniversity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String country;
    private String city;

    private String websiteUrl;
}

