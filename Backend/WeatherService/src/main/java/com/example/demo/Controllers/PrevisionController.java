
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

import com.example.demo.Models.Prevision;
import com.example.demo.Services.OpenMeteoService;
import com.example.demo.Services.PrevisionService;
import com.example.demo.Dto.PrevisionDto;

@RestController
@RequestMapping("/api/Prevision")
public class PrevisionController {
	
	
	

@Autowired
private OpenMeteoService openMeteoService;

// Importer les prévisions depuis Open-Meteo
@GetMapping("/importer/{stationId}")
public List<PrevisionDto> importerPrevisions(
        @PathVariable Long stationId) {

    return PrevisionDto.toDtoList(
            openMeteoService.importerPrevisions(stationId)
    );
}

	

    @Autowired
    private PrevisionService ps;

    // Get all forecasts
    @GetMapping("/getAll")
    public List<PrevisionDto> GetAll() {
        return PrevisionDto.toDtoList(ps.getAll());
    }

    // Get forecast by ID
    @GetMapping("/{id}")
    public PrevisionDto GetPrevision(@PathVariable Long id) {
        return PrevisionDto.toDto(ps.GetPrevision(id));
    }

    // Get forecasts by station ID
    @GetMapping("/getByStation/{stationId}")
    public List<PrevisionDto> GetByStation(
            @PathVariable Long stationId) {

        return PrevisionDto.toDtoList(ps.getByStation(stationId));
    }

    // Add a forecast to a station
    @PostMapping("/create/{stationId}")
    public ResponseEntity<String> create(
            @PathVariable Long stationId,
            @Valid @RequestBody PrevisionDto p) {
        return ps.Add(PrevisionDto.toEntity(p), stationId);
    }

    // Update forecast
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(
            @PathVariable Long id,
            @Valid @RequestBody PrevisionDto p) {

        return ps.update(id, p);
    }

    // Delete forecast
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        return ps.deletePrevision(id);
    }
}
