package com.example.demo.Dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.Models.JournalArrosage;

public record JournalArrosageDto(
        Long id,
        LocalDateTime dateExecution,
        BigDecimal volumeReel,
        String remarque,
        Long programmeId
) {

    // Entity -> DTO
    public static JournalArrosageDto toDto(JournalArrosage journal) {

        return new JournalArrosageDto(
                journal.getId(),
                journal.getDateExecution(),
                journal.getVolumeReel(),
                journal.getRemarque(),
                journal.getProgrammeArrosage() != null
                        ? journal.getProgrammeArrosage().getId()
                        : null
        );
    }

    // DTO -> Entity
    public static JournalArrosage toEntity(JournalArrosageDto dto) {

        JournalArrosage journal = new JournalArrosage();

        journal.setId(dto.id());
        journal.setDateExecution(dto.dateExecution());
        journal.setVolumeReel(dto.volumeReel());
        journal.setRemarque(dto.remarque());

        return journal;
    }

    // List<Entity> -> List<DTO>
    public static List<JournalArrosageDto> toDtoList(
            List<JournalArrosage> journaux) {

        return journaux.stream()
                .map(JournalArrosageDto::toDto)
                .toList();
    }

    // List<DTO> -> List<Entity>
    public static List<JournalArrosage> toEntityList(
            List<JournalArrosageDto> dtos) {

        return dtos.stream()
                .map(JournalArrosageDto::toEntity)
                .toList();
    }
}