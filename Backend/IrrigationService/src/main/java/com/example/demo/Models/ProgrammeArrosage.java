package com.example.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
@Table(name = "programme_arrosage")
public class ProgrammeArrosage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private Long parcelleId;

    @NotNull
    @FutureOrPresent
    @Column(nullable = false)
    private LocalDateTime datePlanifiee;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer duree;

    @NotNull
    @DecimalMin("0.01")
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal volumePrevu;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeProgramme typeProgramme;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutProgramme statut;

    @OneToMany(
        mappedBy = "programmeArrosage",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<JournalArrosage> journaux = new ArrayList<>();

}