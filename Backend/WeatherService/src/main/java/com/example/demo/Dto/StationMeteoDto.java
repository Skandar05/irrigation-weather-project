
package com.example.demo.Dto;

import java.util.List;

import com.example.demo.Models.StationMeteo;

public record StationMeteoDto(

        Long id,
        String nom,
        Double latitude,
        Double longitude,
        String fournisseur

) {

    // Entity -> DTO
    public static StationMeteoDto toDto(StationMeteo station) {

        return new StationMeteoDto(
                station.getId(),
                station.getNom(),
                station.getLatitude(),
                station.getLongitude(),
                station.getFournisseur()
        );
    }

    // DTO -> Entity
    public static StationMeteo toEntity(StationMeteoDto dto) {

        StationMeteo station = new StationMeteo();

        station.setId(dto.id());
        station.setNom(dto.nom());
        station.setLatitude(dto.latitude());
        station.setLongitude(dto.longitude());
        station.setFournisseur(dto.fournisseur());

        return station;
    }

    // List<Entity> -> List<DTO>
    public static List<StationMeteoDto> toDtoList(
            List<StationMeteo> stations) {

        return stations.stream()
                .map(StationMeteoDto::toDto)
                .toList();
    }

    // List<DTO> -> List<Entity>
    public static List<StationMeteo> toEntityList(
            List<StationMeteoDto> dtos) {

        return dtos.stream()
                .map(StationMeteoDto::toEntity)
                .toList();
    }
}
