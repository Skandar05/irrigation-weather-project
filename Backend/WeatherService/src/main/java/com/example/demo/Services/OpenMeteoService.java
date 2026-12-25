
package com.example.demo.Services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Dto.OpenMeteoResponseDto;
import com.example.demo.Models.Prevision;
import com.example.demo.Models.StationMeteo;
import com.example.demo.Repository.PrevisionRepository;
import com.example.demo.Repository.StationMeteoRepository;
import com.example.demo.feign.OpenMeteofeign;

import jakarta.transaction.Transactional;

@Service
public class OpenMeteoService {

    @Autowired
    private OpenMeteofeign openMeteoClient;

    @Autowired
    private StationMeteoRepository smRepo;

    @Autowired
    private PrevisionRepository pRepo;

    // Importer les prévisions Open-Meteo pour une station
    @Transactional
    public List<Prevision> importerPrevisions(Long stationId) {

        // 1. Vérifier l'existence de la station
        StationMeteo station = smRepo.findById(stationId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Station météo non trouvée"
                )
            );

        // 2. Appeler Open-Meteo avec OpenFeign
        OpenMeteoResponseDto response;

        try {
            response = openMeteoClient.getPrevisions(
                station.getLatitude(),
                station.getLongitude(),
                "temperature_2m_max,temperature_2m_min,precipitation_sum,wind_speed_10m_max",
                "auto"
            );

        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_GATEWAY,
                "Impossible de récupérer les données Open-Meteo",
                e
            );
        }

        // 3. Vérifier la réponse
        if (response == null || response.getDaily() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_GATEWAY,
                "Réponse invalide de Open-Meteo"
            );
        }

        OpenMeteoResponseDto.Daily daily = response.getDaily();

        List<String> dates = daily.getTime();

        List<BigDecimal> tempMax = daily.getTemperature2mMax();

        List<BigDecimal> tempMin = daily.getTemperature2mMin();

        List<BigDecimal> pluie = daily.getPrecipitationSum();

        List<BigDecimal> vent = daily.getWindSpeed10mMax();

        // 4. Vérifier les données reçues
        if (dates == null || tempMax == null ||
            tempMin == null || pluie == null || vent == null) {

            throw new ResponseStatusException(
                HttpStatus.BAD_GATEWAY,
                "Données météorologiques incomplètes"
            );
        }

        int size = dates.size();

        if (tempMax.size() != size ||
            tempMin.size() != size ||
            pluie.size() != size ||
            vent.size() != size) {

            throw new ResponseStatusException(
                HttpStatus.BAD_GATEWAY,
                "Les listes de prévisions ont des tailles différentes"
            );
        }

        // 5. Convertir et préparer les prévisions
        List<Prevision> nouvellesPrevisions = new ArrayList<>();

        for (int i = 0; i < size; i++) {

            if (dates.get(i) == null ||
                tempMax.get(i) == null ||
                tempMin.get(i) == null ||
                pluie.get(i) == null ||
                vent.get(i) == null) {

                continue;
            }

            LocalDateTime date;

            try {
                date = LocalDate.parse(dates.get(i)).atStartOfDay();

            } catch (Exception e) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Format de date invalide retourné par Open-Meteo",
                    e
                );
            }

            // Éviter les doublons
            if (pRepo.existsByStationMeteo_IdAndDate(stationId, date)) {
                continue;
            }

            Prevision p = new Prevision();

            p.setDate(date);
            p.setTemperatureMax(tempMax.get(i));
            p.setTemperatureMin(tempMin.get(i));
            p.setPluiePrevue(pluie.get(i));
            p.setVent(vent.get(i));
            p.setStationMeteo(station);

            nouvellesPrevisions.add(p);
        }

        // 6. Enregistrer dans MySQL
        return pRepo.saveAll(nouvellesPrevisions);
    }
}
