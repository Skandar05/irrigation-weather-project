
package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Models.JournalArrosage;
import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Repository.JournalArrosageRepository;
import com.example.demo.Repository.ProgrammeArrosageRepository;

@Service
@Transactional
public class JournalArrosageService {

    @Autowired
    private JournalArrosageRepository jaRepo;

    @Autowired
    private ProgrammeArrosageRepository paRepo;

    // Récupérer tous les journaux
    public List<JournalArrosage> getAll() {
        return jaRepo.findAll();
    }

    // Récupérer un journal par son ID
    public JournalArrosage GetJournal(Long id) {
        return jaRepo.findById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Journal d'arrosage non trouvé"
            )
        );
    }

    // Récupérer les journaux d'un programme
    public List<JournalArrosage> getByProgramme(Long programmeId) {

        paRepo.findById(programmeId).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Programme d'arrosage non trouvé"
            )
        );

        return jaRepo.findByProgrammeArrosage_Id(programmeId);
    }

    // Ajouter un journal à un programme
    public JournalArrosage Add(JournalArrosage j, Long programmeId) {

        ProgrammeArrosage programme = paRepo.findById(programmeId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Programme d'arrosage non trouvé"
                )
            );

        j.setId(null);
        j.setProgrammeArrosage(programme);

        return jaRepo.save(j);
    }

    // Modifier un journal
    public JournalArrosage Update(
            Long id,
            JournalArrosage j,
            Long programmeId) {

        JournalArrosage journalExistant = jaRepo.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Journal d'arrosage non trouvé"
                )
            );

        ProgrammeArrosage programme = paRepo.findById(programmeId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Programme d'arrosage non trouvé"
                )
            );

        journalExistant.setDateExecution(j.getDateExecution());
        journalExistant.setVolumeReel(j.getVolumeReel());
        journalExistant.setRemarque(j.getRemarque());
        journalExistant.setProgrammeArrosage(programme);

        return jaRepo.save(journalExistant);
    }

    // Supprimer un journal
    public void Delete(Long id) {

        JournalArrosage journal = jaRepo.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Journal d'arrosage non trouvé"
                )
            );

        jaRepo.delete(journal);
    }
}
