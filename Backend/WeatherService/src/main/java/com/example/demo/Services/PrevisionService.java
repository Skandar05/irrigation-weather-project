
package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Models.Prevision;
import com.example.demo.Models.StationMeteo;
import com.example.demo.Repository.PrevisionRepository;
import com.example.demo.Repository.StationMeteoRepository;
import com.example.demo.Dto.PrevisionDto;

@Service
public class PrevisionService {

    @Autowired
    private PrevisionRepository pRepo;

    @Autowired
    private StationMeteoRepository smRepo;

    // Get all previsions
    public List<Prevision> getAll() {
        return pRepo.findAll();
    }

    // Get prevision by ID
    public Prevision GetPrevision(Long id) {

        return pRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Prevision not found"
                )
        );
    }

    // Get previsions by station
    public List<Prevision> getByStation(Long stationId) {

        smRepo.findById(stationId).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Station meteo not found"
                )
        );

        return pRepo.findByStationMeteoId(stationId);
    }

    // Add prevision
    public ResponseEntity<String> Add(Prevision p, Long stationId) {

        StationMeteo station = smRepo.findById(stationId).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Station meteo not found"
                )
        );

        p.setStationMeteo(station);

        pRepo.save(p);

        return ResponseEntity.ok("Prevision saved successfully");
    }

    // Update prevision
    public ResponseEntity<String> update(Long id, PrevisionDto previsionDto) {

        Prevision p = pRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Prevision not found"
                )
        );

        StationMeteo station = smRepo.findById(previsionDto.stationId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Station meteo not found"
                        )
                );

        p.setDate(previsionDto.date());
        p.setTemperatureMax(previsionDto.temperatureMax());
        p.setTemperatureMin(previsionDto.temperatureMin());
        p.setPluiePrevue(previsionDto.pluiePrevue());
        p.setVent(previsionDto.vent());

        p.setStationMeteo(station);

        pRepo.save(p);

        return ResponseEntity.ok("Prevision updated successfully");
    }

    // Delete prevision
    public ResponseEntity<String> deletePrevision(Long id) {

        pRepo.findById(id).ifPresentOrElse(
                p -> pRepo.deleteById(id),
                () -> {
                    throw new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Prevision not found"
                    );
                }
        );

        return ResponseEntity.ok("Prevision deleted successfully");
    }
}
