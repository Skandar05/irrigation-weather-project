
package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Dto.OpenMeteoResponseDto;
import com.example.demo.Models.Prevision;
import com.example.demo.Services.OpenMeteoService;
import com.example.demo.feign.OpenMeteofeign;

@RestController
@RequestMapping("/api/OpenMeteo")
public class OpenMeteoController {

    @Autowired
    private OpenMeteoService openMeteoService;
    @Autowired
    private OpenMeteofeign openMeteoClient;

    // Importer les prévisions Open-Meteo
    @PostMapping("/importer/{stationId}")
    public ResponseEntity<List<Prevision>> importerPrevisions(
            @PathVariable Long stationId) {

        List<Prevision> previsions =
                openMeteoService.importerPrevisions(stationId);

        return ResponseEntity.ok(previsions);
    }
}
    
  
