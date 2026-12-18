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

import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Services.ProgrammeArrosageService;
import com.example.demo.Dto.ProgrammeArrosageDto;

@RestController
@RequestMapping("/api/ProgrammeArrosage")
public class ProgrammeArrosageController {

    @Autowired
    private ProgrammeArrosageService ps;

    // Récupérer tous les programmes
    @GetMapping("/getAll")
    public List<ProgrammeArrosageDto> GetAll() {

        return ProgrammeArrosageDto.toDtoList(ps.getAll());
    }

    // Récupérer un programme par ID
    @GetMapping("/{id}")
    public ProgrammeArrosageDto GetProgramme(@PathVariable Long id) {

        return ProgrammeArrosageDto.toDto(ps.GetProgramme(id));
    }

    // Ajouter un programme
    @PostMapping("/create")
    public ResponseEntity<ProgrammeArrosageDto> create(
            @Valid @RequestBody ProgrammeArrosageDto p) {

        ProgrammeArrosage programme =
                ps.Add(ProgrammeArrosageDto.toEntity(p));

        return ResponseEntity.ok(
                ProgrammeArrosageDto.toDto(programme)
        );
    }

    // Modifier un programme
    @PutMapping("/update/{id}")
    public ResponseEntity<ProgrammeArrosageDto> update(
            @PathVariable Long id,
            @Valid @RequestBody ProgrammeArrosageDto p) {

        ProgrammeArrosage programme =
                ps.Update(id, ProgrammeArrosageDto.toEntity(p));

        return ResponseEntity.ok(
                ProgrammeArrosageDto.toDto(programme)
        );
    }

    // Supprimer un programme
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        ps.Delete(id);

        return ResponseEntity.ok(
                "Programme d'arrosage deleted successfully"
        );
    }
}