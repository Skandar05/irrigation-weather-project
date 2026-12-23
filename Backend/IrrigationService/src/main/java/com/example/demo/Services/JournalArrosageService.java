package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Models.JournalArrosage;
import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Repository.JournalArrosageRepository;
import com.example.demo.Repository.ProgrammeArrosageRepository;
import com.example.demo.Dto.JournalArrosageDto;

@Service
@Transactional
public class JournalArrosageService {

    @Autowired
    private JournalArrosageRepository jaRepo;

    @Autowired
    private ProgrammeArrosageRepository paRepo;

    // Get all journals
    public List<JournalArrosage> getAll() {
        return jaRepo.findAll();
    }

    // Get journal by ID
    public JournalArrosage GetJournal(Long id) {

        return jaRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Journal d'arrosage non trouvé"
                )
        );
    }

    // Get journals by programme
    public List<JournalArrosage> getByProgramme(Long programmeId) {

        paRepo.findById(programmeId).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Programme d'arrosage non trouvé"
                )
        );

        return jaRepo.findByProgrammeArrosage_Id(programmeId);
    }

    // Add journal
    public ResponseEntity<String> Add(JournalArrosage j, Long programmeId) {

        ProgrammeArrosage programme = paRepo.findById(programmeId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Programme d'arrosage non trouvé"
                        )
                );

        j.setId(null);
        j.setProgrammeArrosage(programme);

        jaRepo.save(j);

        return ResponseEntity.ok("Journal d'arrosage saved successfully");
    }

    // Update journal
    public ResponseEntity<String> Update(
            Long id,
            JournalArrosage journalDto,
            Long programmeId) {

        JournalArrosage j = jaRepo.findById(id).orElseThrow(() ->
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

        j.setDateExecution(journalDto.getDateExecution());
        j.setVolumeReel(journalDto.getVolumeReel());
        j.setRemarque(journalDto.getRemarque());

        j.setProgrammeArrosage(programme);

        jaRepo.save(j);

        return ResponseEntity.ok("Journal d'arrosage updated successfully");
    }

    // Delete journal
    public ResponseEntity<String> Delete(Long id) {
        jaRepo.findById(id).ifPresentOrElse(
                j -> jaRepo.deleteById(id),
                () -> {
                    throw new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Journal d'arrosage non trouvé"
                    );
                }
        );

        return ResponseEntity.ok("Journal d'arrosage deleted successfully");
    }
}