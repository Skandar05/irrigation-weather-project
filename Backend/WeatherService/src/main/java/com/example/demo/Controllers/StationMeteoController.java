
package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.example.demo.Models.StationMeteo;
import com.example.demo.Services.StationMeteoService;
import com.example.demo.Dto.StationMeteoDto;

@RestController
@RequestMapping("/api/StationMeteo")
public class StationMeteoController {

    @Autowired
    private StationMeteoService ss;

    // Get all stations
    @GetMapping("/getAll")
    public List<StationMeteoDto> GetAll() {
        return StationMeteoDto.toDtoList(ss.getAll());
    }

    // Get station by ID
    @GetMapping("/{id}")
    public StationMeteoDto GetStation(@PathVariable Long id) {
        return StationMeteoDto.toDto(ss.GetStation(id));
    }

    // Add a new station
    @PostMapping("/create")
    public ResponseEntity<String> create(
            @Valid @RequestBody StationMeteoDto s) {

        StationMeteo station = StationMeteoDto.toEntity(s);

        return ss.Add(station);
    }

    // Update station
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(
            @PathVariable Long id,
            @Valid @RequestBody StationMeteoDto s) {

        return ss.update(id, s);
    }

    // Delete station
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        return ss.deleteStation(id);
    }
}
