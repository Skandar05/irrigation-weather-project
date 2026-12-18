package com.example.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
@Table(name = "journal_arrosage")
public class JournalArrosage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dateExecution;

    @NotNull
    @DecimalMin("0.01")
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal volumeReel;

    @Size(max = 500)
    private String remarque;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "programme_id", nullable = false)
    private ProgrammeArrosage programmeArrosage;

}