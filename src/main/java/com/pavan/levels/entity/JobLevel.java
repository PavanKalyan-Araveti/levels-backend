package com.pavan.levels.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job_levels")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String levelName;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
