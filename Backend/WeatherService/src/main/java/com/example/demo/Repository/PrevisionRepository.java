package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.Prevision;

public interface PrevisionRepository
        extends JpaRepository<Prevision, Long> {

    List<Prevision> findByStationMeteoId(Long stationId);
}