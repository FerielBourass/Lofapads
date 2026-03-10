package com.lofapads.service;

import com.lofapads.dto.HangarRequest;
import com.lofapads.entity.Agriculteur;
import com.lofapads.entity.Hangar;
import com.lofapads.repository.AgriculteurRepository;
import com.lofapads.repository.HangarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HangarService {

    private final HangarRepository hangarRepository;
    private final AgriculteurRepository agriculteurRepository;

    public HangarService(HangarRepository hangarRepository,
                         AgriculteurRepository agriculteurRepository) {
        this.hangarRepository = hangarRepository;
        this.agriculteurRepository = agriculteurRepository;
    }

    @Transactional
    public Hangar creerHangar(HangarRequest request) {
        Agriculteur agriculteur = agriculteurRepository.findById(request.getAgriculteurId())
                .orElseThrow(() -> new RuntimeException(
                        "Agriculteur introuvable: " + request.getAgriculteurId()));

        Hangar hangar = Hangar.builder()
                .nom(request.getNom())
                .localisation(request.getLocalisation())
                .capacite(request.getCapacite())
                .description(request.getDescription())
                .agriculteur(agriculteur)
                .build();

        return hangarRepository.save(hangar);
    }

    public List<Hangar> getHangarsByAgriculteur(Long agriculteurId) {
        return hangarRepository.findByAgriculteurId(agriculteurId);
    }

    public Hangar getHangar(Long id) {
        return hangarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hangar introuvable: " + id));
    }

    @Transactional
    public void supprimerHangar(Long id) {
        hangarRepository.deleteById(id);
    }
}
