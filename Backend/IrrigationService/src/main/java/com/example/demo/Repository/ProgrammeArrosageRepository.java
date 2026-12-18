
package com.example.demo.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Models.StatutProgramme;
import com.example.demo.Models.TypeProgramme;


public interface ProgrammeArrosageRepository extends JpaRepository<ProgrammeArrosage, Long> {

    // Rechercher les programmes d'une parcelle
    List<ProgrammeArrosage> findByParcelleId(Long parcelleId);

    // Rechercher les programmes selon leur statut
    List<ProgrammeArrosage> findByStatut(StatutProgramme statut);

    // Rechercher les programmes automatiques ou manuels
    List<ProgrammeArrosage> findByTypeProgramme(TypeProgramme typeProgramme);

    // Rechercher les programmes entre deux dates
    List<ProgrammeArrosage> findByDatePlanifieeBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );

    // Rechercher les programmes d'une parcelle selon leur statut
    List<ProgrammeArrosage> findByParcelleIdAndStatut(
            Long parcelleId,
            StatutProgramme statut
    );
}
