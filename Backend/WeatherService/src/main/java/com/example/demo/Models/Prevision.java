
package com.example.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.Data;


@Entity
@Data
@Table(
    name = "prevision",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"station_id", "date_prevision"}
        )
    }
)
public class Prevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La date de prévision est obligatoire")
    @Column(name = "date_prevision", nullable = false)
    private LocalDateTime date;

    @NotNull(message = "La température maximale est obligatoire")
    @Digits(integer = 3, fraction = 2,
            message = "Format invalide pour la température maximale")
    @DecimalMin(value = "-100.0", message = "Température maximale invalide")
    @DecimalMax(value = "70.0", message = "Température maximale invalide")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal temperatureMax;

    @NotNull(message = "La température minimale est obligatoire")
    @Digits(integer = 3, fraction = 2,
            message = "Format invalide pour la température minimale")
    @DecimalMin(value = "-100.0", message = "Température minimale invalide")
    @DecimalMax(value = "70.0", message = "Température minimale invalide")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal temperatureMin;

    @NotNull(message = "La quantité de pluie est obligatoire")
    @PositiveOrZero(message = "La quantité de pluie ne peut pas être négative")
    @Digits(integer = 6, fraction = 2,
            message = "Format invalide pour la quantité de pluie")
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal pluiePrevue;

    @NotNull(message = "La vitesse du vent est obligatoire")
    @PositiveOrZero(message = "La vitesse du vent ne peut pas être négative")
    @Digits(integer = 6, fraction = 2,
            message = "Format invalide pour la vitesse du vent")
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal vent;

    @NotNull(message = "La station météo est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "station_id", nullable = false)
  
    private StationMeteo stationMeteo;
}
