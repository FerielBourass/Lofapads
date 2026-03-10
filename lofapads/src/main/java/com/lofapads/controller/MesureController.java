package com.lofapads.controller;

import com.lofapads.dto.MesureRequest;
import com.lofapads.dto.MesureResponse;
import com.lofapads.service.MesureService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/mesures")
public class MesureController {

    private static final Logger log = LoggerFactory.getLogger(MesureController.class);

    private final MesureService mesureService;

    public MesureController(MesureService mesureService) {
        this.mesureService = mesureService;
    }

    @PostMapping("/capteur")
    public ResponseEntity<MesureResponse> recevoirMesureCapteur(
            @Valid @RequestBody MesureRequest request) {

        log.info("Données ESP32 reçues - HangarId: {}, Temp: {}°C, Hum: {}%, Lum: {} lux",
                request.getHangarId(), request.getTemperature(),
                request.getHumidite(), request.getLuminosite());

        MesureResponse response = mesureService.traiterMesureESP32(request);

        log.info("Mesure traitée - THI: {} | Stress: {} | Alerte: {}",
                response.getThi(), response.getNiveauStress(), response.getAlerteDeclenchee());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/hangar/{hangarId}")
    @PreAuthorize("hasAnyRole('AGRICULTEUR', 'ADMIN')")
    public ResponseEntity<List<MesureResponse>> getMesuresByHangar(@PathVariable Long hangarId) {
        return ResponseEntity.ok(mesureService.getMesuresByHangar(hangarId));
    }

    @GetMapping("/hangar/{hangarId}/derniere")
    @PreAuthorize("hasAnyRole('AGRICULTEUR', 'ADMIN')")
    public ResponseEntity<MesureResponse> getDerniereMesure(@PathVariable Long hangarId) {
        return ResponseEntity.ok(mesureService.getDerniereMesure(hangarId));
    }

    @GetMapping("/hangar/{hangarId}/periode")
    @PreAuthorize("hasAnyRole('AGRICULTEUR', 'ADMIN')")
    public ResponseEntity<List<MesureResponse>> getMesuresPeriode(
            @PathVariable Long hangarId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        return ResponseEntity.ok(mesureService.getMesuresPeriode(hangarId, debut, fin));
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("Lofapads API OK - " + LocalDateTime.now());
    }
}
