package com.example.demo.Dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Models.TypeProgramme;
import com.example.demo.Models.StatutProgramme;

public record ProgrammeArrosageDto(

        Long id,
        Long parcelleId,
        LocalDateTime datePlanifiee,
        Integer duree,
        BigDecimal volumePrevu,
        TypeProgramme typeProgramme,
        StatutProgramme statut,
        List<JournalArrosageDto> journaux

) {

    // Entity -> DTO
    public static ProgrammeArrosageDto toDto(
            ProgrammeArrosage programme) {

        return new ProgrammeArrosageDto(

                programme.getId(),
                programme.getParcelleId(),
                programme.getDatePlanifiee(),
                programme.getDuree(),
                programme.getVolumePrevu(),
                programme.getTypeProgramme(),
                programme.getStatut(),

                programme.getJournaux() == null
                        ? List.of()
                        : JournalArrosageDto.toDtoList(
                                programme.getJournaux()
                        )
        );
    }

    // DTO -> Entity
    public static ProgrammeArrosage toEntity(
            ProgrammeArrosageDto dto) {

        ProgrammeArrosage programme = new ProgrammeArrosage();

        programme.setId(dto.id());
        programme.setParcelleId(dto.parcelleId());
        programme.setDatePlanifiee(dto.datePlanifiee());
        programme.setDuree(dto.duree());
        programme.setVolumePrevu(dto.volumePrevu());
        programme.setTypeProgramme(dto.typeProgramme());
        programme.setStatut(dto.statut());

        return programme;
    }

    // List<Entity> -> List<DTO>
    public static List<ProgrammeArrosageDto> toDtoList(
            List<ProgrammeArrosage> programmes) {

        return programmes.stream()
                .map(ProgrammeArrosageDto::toDto)
                .toList();
    }

    // List<DTO> -> List<Entity>
    public static List<ProgrammeArrosage> toEntityList(
            List<ProgrammeArrosageDto> dtos) {

        return dtos.stream()
                .map(ProgrammeArrosageDto::toEntity)
                .toList();
    }
}