package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.StationMeteo;

public interface StationMeteoRepository
        extends JpaRepository<StationMeteo, Long> {

}