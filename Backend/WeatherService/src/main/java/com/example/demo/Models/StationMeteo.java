
package com.example.demo.Models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.Data;


@Entity
@Data
@Table(name = "station_meteo")
public class StationMeteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la station est obligatoire")
    @Size(min = 2, max = 100,
          message = "Le nom doit contenir entre 2 et 100 caractères")
    @Column(nullable = false, length = 100)
    
    private String nom;

    @NotNull(message = "La latitude est obligatoire")
    @DecimalMin(value = "-90.0", message = "La latitude doit être supérieure ou égale à -90")
    @DecimalMax(value = "90.0", message = "La latitude doit être inférieure ou égale à 90")
    @Column(nullable = false)
    private Double latitude;

    @NotNull(message = "La longitude est obligatoire")
    @DecimalMin(value = "-180.0", message = "La longitude doit être supérieure ou égale à -180")
    @DecimalMax(value = "180.0", message = "La longitude doit être inférieure ou égale à 180")
    @Column(nullable = false)
    private Double longitude;

    @NotBlank(message = "Le fournisseur météo est obligatoire")
    @Size(max = 100, message = "Le fournisseur ne doit pas dépasser 100 caractères")
    @Column(nullable = false, length = 100)
    private String fournisseur;

    @OneToMany(
        mappedBy = "stationMeteo",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    
    private List<Prevision> previsions = new ArrayList<>();
}
