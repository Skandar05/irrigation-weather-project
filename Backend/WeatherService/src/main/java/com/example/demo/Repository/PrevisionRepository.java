package com.example.demo.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.Prevision;

public interface PrevisionRepository
        extends JpaRepository<Prevision, Long> {

    List<Prevision> findByStationMeteoId(Long stationId);
    boolean existsByStationMeteo_IdAndDate(Long stationId,LocalDateTime date);
   
}