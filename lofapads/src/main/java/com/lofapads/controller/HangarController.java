package com.lofapads.controller;

import com.lofapads.dto.HangarRequest;
import com.lofapads.entity.Hangar;
import com.lofapads.service.HangarService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hangars")
public class HangarController {

    private final HangarService hangarService;

    public HangarController(HangarService hangarService) {
        this.hangarService = hangarService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Hangar> creerHangar(@Valid @RequestBody HangarRequest request) {
        Hangar hangar = hangarService.creerHangar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(hangar);
    }

    @GetMapping("/agriculteur/{agriculteurId}")
    @PreAuthorize("hasAnyRole('AGRICULTEUR', 'ADMIN')")
    public ResponseEntity<List<Hangar>> getHangarsByAgriculteur(@PathVariable Long agriculteurId) {
        return ResponseEntity.ok(hangarService.getHangarsByAgriculteur(agriculteurId));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('AGRICULTEUR', 'ADMIN')")
    public ResponseEntity<Hangar> getHangar(@PathVariable Long id) {
        return ResponseEntity.ok(hangarService.getHangar(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> supprimerHangar(@PathVariable Long id) {
        hangarService.supprimerHangar(id);
        return ResponseEntity.noContent().build();
    }
}