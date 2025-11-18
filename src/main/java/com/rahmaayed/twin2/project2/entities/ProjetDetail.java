package com.rahmaayed.twin2.project2.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "projet_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String technologie;

    private Long cout;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

}
