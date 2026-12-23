
package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Dto.PrevisionMeteoDto;
import com.example.demo.Models.ProgrammeArrosage;
import com.example.demo.Repository.ProgrammeArrosageRepository;
import com.example.demo.feign.PrevisionMetoFeign;

@Service
@Transactional
public class ProgrammeArrosageService {
	@Autowired
	private PrevisionMetoFeign weatherFeign;

    @Autowired
    private ProgrammeArrosageRepository paRepo;
    
 // Récupérer les prévisions météo d'une station
    public List<PrevisionMeteoDto> getPrevisionsMeteo(Long stationId) {

        return weatherFeign.getByStation(stationId);

    }

    // Récupérer tous les programmes
    public List<ProgrammeArrosage> getAll() {
        return paRepo.findAll();
    }

    // Récupérer un programme par son ID
    public ProgrammeArrosage GetProgramme(Long id) {
        return paRepo.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND,"Programme d'arrosage non trouvé")
        );
    }

    // Ajouter un programme
    public ResponseEntity<String> Add(ProgrammeArrosage p) {
         paRepo.save(p);
         return ResponseEntity.ok("");
    }

    // Modifier un programme
    public ProgrammeArrosage Update(Long id, ProgrammeArrosage p) {

        ProgrammeArrosage programmeExistant = paRepo.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Programme d'arrosage non trouvé"
                )
            );

        programmeExistant.setParcelleId(p.getParcelleId());
        programmeExistant.setDatePlanifiee(p.getDatePlanifiee());
        programmeExistant.setDuree(p.getDuree());
        programmeExistant.setVolumePrevu(p.getVolumePrevu());
        programmeExistant.setTypeProgramme(p.getTypeProgramme());
        programmeExistant.setStatut(p.getStatut());

        return paRepo.save(programmeExistant);
    }

    // Supprimer un programme
    public ResponseEntity<String> Delete(Long id) {
        paRepo.findById(id).ifPresentOrElse(
            programme -> {
                paRepo.deleteById(id);
            },
            () -> {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Programme d'arrosage non trouvé");
            }
        );
        return ResponseEntity.ok("Programme d'arrosage supprimé avec succès");
    }
    
}
