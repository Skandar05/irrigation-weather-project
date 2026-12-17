
package com.example.demo.Dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.Models.Prevision;

public record PrevisionDto(

        Long id,
        LocalDateTime date,
        BigDecimal temperatureMax,
        BigDecimal temperatureMin,
        BigDecimal pluiePrevue,
        BigDecimal vent,
        Long stationId,
        String nomStation

) {

    // Entity -> DTO
    public static PrevisionDto toDto(Prevision prevision) {

        return new PrevisionDto(
                prevision.getId(),
                prevision.getDate(),
                prevision.getTemperatureMax(),
                prevision.getTemperatureMin(),
                prevision.getPluiePrevue(),
                prevision.getVent(),
                prevision.getStationMeteo().getId(),
                prevision.getStationMeteo().getNom()
        );
    }

    // DTO -> Entity
    public static Prevision toEntity(PrevisionDto dto) {

        Prevision prevision = new Prevision();

        prevision.setId(dto.id());
        prevision.setDate(dto.date());
        prevision.setTemperatureMax(dto.temperatureMax());
        prevision.setTemperatureMin(dto.temperatureMin());
        prevision.setPluiePrevue(dto.pluiePrevue());
        prevision.setVent(dto.vent());

        return prevision;
    }

    // List<Entity> -> List<DTO>
    public static List<PrevisionDto> toDtoList(
            List<Prevision> previsions) {

        return previsions.stream()
                .map(PrevisionDto::toDto)
                .toList();
    }

    // List<DTO> -> List<Entity>
    public static List<Prevision> toEntityList(
            List<PrevisionDto> dtos) {

        return dtos.stream()
                .map(PrevisionDto::toEntity)
                .toList();
    }
}
