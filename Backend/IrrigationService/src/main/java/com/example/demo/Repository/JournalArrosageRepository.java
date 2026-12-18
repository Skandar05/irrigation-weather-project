
package com.example.demo.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.Models.JournalArrosage;


public interface JournalArrosageRepository extends JpaRepository<JournalArrosage, Long> {

    // Récupérer les journaux d'un programme
    List<JournalArrosage> findByProgrammeArrosage_Id(Long programmeId);


    // Rechercher les journaux entre deux dates
    List<JournalArrosage> findByDateExecutionBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );
}
