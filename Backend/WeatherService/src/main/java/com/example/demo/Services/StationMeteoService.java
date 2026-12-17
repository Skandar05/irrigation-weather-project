
package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Models.StationMeteo;
import com.example.demo.Repository.StationMeteoRepository;
import com.example.demo.Dto.StationMeteoDto;

@Service
public class StationMeteoService {

    @Autowired
    private StationMeteoRepository smRepo;

    // Get all stations
    public List<StationMeteo> getAll() {
        return smRepo.findAll();
    }

    // Get station by ID
    public StationMeteo GetStation(Long id) {

        return smRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Station meteo not found"
                )
        );
    }

    // Add station
    public ResponseEntity<String> Add(StationMeteo s) {

        smRepo.save(s);

        return ResponseEntity.ok("Station saved successfully");
    }

    // Update station
    public ResponseEntity<String> update(Long id, StationMeteoDto stationDto) {

        StationMeteo s = smRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Station meteo not found"
                )
        );

        s.setNom(stationDto.nom());
        s.setLatitude(stationDto.latitude());
        s.setLongitude(stationDto.longitude());
        s.setFournisseur(stationDto.fournisseur());

        smRepo.save(s);

        return ResponseEntity.ok("Station updated successfully");
    }

    // Delete station
    public ResponseEntity<String> deleteStation(Long id) {

        smRepo.findById(id).ifPresentOrElse(
                s -> smRepo.deleteById(id),
                () -> {
                    throw new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Station meteo not found"
                    );
                }
        );

        return ResponseEntity.ok("Station deleted successfully");
    }
}
