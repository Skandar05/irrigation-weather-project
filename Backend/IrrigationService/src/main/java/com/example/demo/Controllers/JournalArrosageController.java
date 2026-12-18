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

import com.example.demo.Models.JournalArrosage;
import com.example.demo.Services.JournalArrosageService;
import com.example.demo.Dto.JournalArrosageDto;

@RestController
@RequestMapping("/api/JournalArrosage")
public class JournalArrosageController {

    @Autowired
    private JournalArrosageService js;

    // Récupérer tous les journaux
    @GetMapping("/getAll")
    public List<JournalArrosageDto> GetAll() {

        return JournalArrosageDto.toDtoList(js.getAll());
    }

    // Récupérer un journal par ID
    @GetMapping("/{id}")
    public JournalArrosageDto GetJournal(@PathVariable Long id) {

        return JournalArrosageDto.toDto(js.GetJournal(id));
    }

    // Récupérer les journaux d'un programme
    @GetMapping("/getByProgramme/{programmeId}")
    public List<JournalArrosageDto> GetByProgramme(
            @PathVariable Long programmeId) {

        return JournalArrosageDto.toDtoList(
                js.getByProgramme(programmeId)
        );
    }

    // Ajouter un journal à un programme
    @PostMapping("/create/{programmeId}")
    public ResponseEntity<JournalArrosageDto> create(
            @PathVariable Long programmeId,
            @Valid @RequestBody JournalArrosageDto j) {

        JournalArrosage journal =
                js.Add(JournalArrosageDto.toEntity(j), programmeId);

        return ResponseEntity.ok(
                JournalArrosageDto.toDto(journal)
        );
    }

    // Modifier un journal
    @PutMapping("/update/{id}/{programmeId}")
    public ResponseEntity<JournalArrosageDto> update(
            @PathVariable Long id,
            @PathVariable Long programmeId,
            @Valid @RequestBody JournalArrosageDto j) {

        JournalArrosage journal =
                js.Update(id, JournalArrosageDto.toEntity(j), programmeId);

        return ResponseEntity.ok(
                JournalArrosageDto.toDto(journal)
        );
    }

    // Supprimer un journal
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        js.Delete(id);

        return ResponseEntity.ok(
                "Journal d'arrosage deleted successfully"
        );
    }
}