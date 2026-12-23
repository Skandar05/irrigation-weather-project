package com.example.demo.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Dto.PrevisionMeteoDto;

@FeignClient(name = "weatherService")
public interface PrevisionMetoFeign {

    // Récupérer les prévisions d'une station météo
    @GetMapping("/api/Prevision/getByStation/{stationId}")
    public List<PrevisionMeteoDto> getByStation(@PathVariable Long stationId);

}
