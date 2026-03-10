package com.lofapads.service;

import com.lofapads.dto.MesureRequest;
import com.lofapads.dto.MesureResponse;
import com.lofapads.entity.Agriculteur;
import com.lofapads.entity.Hangar;
import com.lofapads.entity.Mesure;
import com.lofapads.entity.Threshold;
import com.lofapads.repository.HangarRepository;
import com.lofapads.repository.MesureRepository;
import com.lofapads.repository.ThresholdRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MesureService {

    private static final Logger log = LoggerFactory.getLogger(MesureService.class);

    // ── Seuils par défaut si l'agriculteur n'a pas configuré de Threshold ──
    private static final double QUALITE_AIR_DEFAUT_MAX = 60.0;  // > 60% = air dégradé
    private static final double NIVEAU_EAU_DEFAUT_MIN  = 20.0;  // < 20% = réservoir presque vide
    private static final double DEBIT_EAU_DEFAUT_MIN   = 0.1;   // < 0.1 L/min = fuite ou arrêt

    private final MesureRepository    mesureRepository;
    private final HangarRepository    hangarRepository;
    private final ThresholdRepository thresholdRepository;

    public MesureService(MesureRepository mesureRepository,
                         HangarRepository hangarRepository,
                         ThresholdRepository thresholdRepository) {
        this.mesureRepository    = mesureRepository;
        this.hangarRepository    = hangarRepository;
        this.thresholdRepository = thresholdRepository;
    }

    // ════════════════════════════════════════════════
    //  TRAITEMENT PRINCIPAL — appelé par MesureController
    // ════════════════════════════════════════════════
    @Transactional
    public MesureResponse traiterMesureESP32(MesureRequest request) {

        // 1. Résoudre le hangar + agriculteur en une seule requête
        Hangar hangar = hangarRepository.findByIdWithAgriculteur(request.getHangarId())
                .orElseThrow(() -> new RuntimeException(
                        "Hangar introuvable avec l'ID: " + request.getHangarId()));

        Agriculteur agriculteur = hangar.getAgriculteur();
        log.info("Mesure reçue — hangar='{}' | agriculteur='{} {}'",
                hangar.getNom(), agriculteur.getPrenom(), agriculteur.getNom());

        // 2. Calculer THI (Temperature Humidity Index)
        double thi = calculerTHI(request.getTemperature(), request.getHumidite());
        Mesure.NiveauStress niveauStress = determinerNiveauStress(thi);
        log.debug("THI calculé={} | NiveauStress={}", thi, niveauStress);

        // 3. Vérifier tous les seuils (7 paramètres possibles)
        List<String> alertes = verifierToutesAlertes(request, thi, agriculteur.getId());
        boolean alerteDeclenchee = !alertes.isEmpty();
        String messageAlerte = alerteDeclenchee ? String.join(" | ", alertes) : null;

        if (alerteDeclenchee) {
            log.warn("ALERTE hangar='{}' : {}", hangar.getNom(), messageAlerte);
        }

        // 4. Construire et persister l'entité Mesure
        Mesure mesure = Mesure.builder()
                .temperature(request.getTemperature())
                .humidite(request.getHumidite())
                .luminosite(request.getLuminosite())
                .qualiteAir(request.getQualiteAir())     // peut être null si capteur absent
                .niveauEau(request.getNiveauEau())        // peut être null si capteur absent
                .debitEau(request.getDebitEau())          // peut être null si capteur absent
                .thi(thi)
                .niveauStress(niveauStress)
                .timestamp(LocalDateTime.now())
                .alerteDeclenchee(alerteDeclenchee)
                .messageAlerte(messageAlerte)
                .hangar(hangar)
                .build();

        Mesure savedMesure = mesureRepository.save(mesure);
        log.info("Mesure sauvegardée id={}", savedMesure.getId());

        return MesureResponse.fromEntity(savedMesure);
    }

    // ════════════════════════════════════════════════
    //  CALCUL THI
    // ════════════════════════════════════════════════
    public double calculerTHI(double temperatureCelsius, double humiditeRelative) {
        double tF = (temperatureCelsius * 9.0 / 5.0) + 32.0;
        double thi = tF - (0.55 - 0.0055 * humiditeRelative) * (tF - 58.0);
        return Math.round(thi * 100.0) / 100.0;
    }

    public Mesure.NiveauStress determinerNiveauStress(double thi) {
        if (thi < 72)       return Mesure.NiveauStress.OPTIMAL;
        else if (thi <= 78) return Mesure.NiveauStress.MODERE;
        else                return Mesure.NiveauStress.SEVERE;
    }

    // ════════════════════════════════════════════════
    //  VÉRIFICATION DE TOUTES LES ALERTES (7 paramètres)
    // ════════════════════════════════════════════════
    public List<String> verifierToutesAlertes(MesureRequest request, double thi, Long agriculteurId) {
        List<String> alertes = new ArrayList<>();

        // ── 1. TEMPÉRATURE (DHT22) ────────────────
        verifierSeuil(
            thresholdRepository.findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.TEMPERATURE),
            request.getTemperature(), "Température", "°C", alertes
        );

        // ── 2. HUMIDITÉ (DHT22) ───────────────────
        verifierSeuil(
            thresholdRepository.findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.HUMIDITE),
            request.getHumidite(), "Humidité", "%", alertes
        );

        // ── 3. LUMINOSITÉ (LDR) ───────────────────
        verifierSeuil(
            thresholdRepository.findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.LUMINOSITE),
            request.getLuminosite(), "Luminosité", "lux", alertes
        );

        // ── 4. THI (calculé) ──────────────────────
        Optional<Threshold> seuilTHI = thresholdRepository
                .findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.THI);
        seuilTHI.ifPresentOrElse(
            seuil -> {
                if (thi > seuil.getMaxValue())
                    alertes.add(String.format("THI critique: %.2f (max configuré: %.1f)", thi, seuil.getMaxValue()));
            },
            () -> {
                // Fallback sur les seuils biologiques standard
                if (thi > 78)
                    alertes.add(String.format("THI stress SEVERE: %.2f (seuil biologique: 78)", thi));
                else if (thi >= 72)
                    alertes.add(String.format("THI stress MODERE: %.2f (seuil biologique: 72)", thi));
            }
        );

        // ── 5. QUALITÉ DE L'AIR (MQ-135) ─────────
        if (request.getQualiteAir() != null) {
            Optional<Threshold> seuilAir = thresholdRepository
                    .findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.QUALITE_AIR);
            seuilAir.ifPresentOrElse(
                seuil -> verifierSeuilSimple(request.getQualiteAir(), seuil, "Qualité air", "%", alertes),
                () -> {
                    // Fallback seuil par défaut
                    if (request.getQualiteAir() > QUALITE_AIR_DEFAUT_MAX)
                        alertes.add(String.format(
                            "Qualité de l'air dégradée: %.1f%% (seuil par défaut: >%.0f%%)",
                            request.getQualiteAir(), QUALITE_AIR_DEFAUT_MAX));
                }
            );
        }

        // ── 6. NIVEAU D'EAU (HC-SR04) ────────────
        if (request.getNiveauEau() != null) {
            Optional<Threshold> seuilEau = thresholdRepository
                    .findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.NIVEAU_EAU);
            seuilEau.ifPresentOrElse(
                seuil -> verifierSeuilSimple(request.getNiveauEau(), seuil, "Niveau eau", "%", alertes),
                () -> {
                    if (request.getNiveauEau() < NIVEAU_EAU_DEFAUT_MIN)
                        alertes.add(String.format(
                            "Réservoir presque vide: %.1f%% (seuil par défaut: <%.0f%%)",
                            request.getNiveauEau(), NIVEAU_EAU_DEFAUT_MIN));
                }
            );
        }

        // ── 7. DÉBIT D'EAU (YF-S201) ─────────────
        if (request.getDebitEau() != null) {
            Optional<Threshold> seuilDebit = thresholdRepository
                    .findByAgriculteurIdAndParametre(agriculteurId, Threshold.TypeParametre.DEBIT_EAU);
            seuilDebit.ifPresentOrElse(
                seuil -> verifierSeuilSimple(request.getDebitEau(), seuil, "Débit eau", "L/min", alertes),
                () -> {
                    if (request.getDebitEau() < DEBIT_EAU_DEFAUT_MIN)
                        alertes.add(String.format(
                            "Débit eau anormal: %.3f L/min (seuil par défaut: <%.1f L/min)",
                            request.getDebitEau(), DEBIT_EAU_DEFAUT_MIN));
                }
            );
        }

        return alertes;
    }

    // ════════════════════════════════════════════════
    //  HELPERS INTERNES
    // ════════════════════════════════════════════════

    /**
     * Vérifie min ET max d'un seuil — ajoute un message si hors plage.
     */
    private void verifierSeuil(Optional<Threshold> seuilOpt, Double valeur,
                                String nom, String unite, List<String> alertes) {
        if (valeur == null) return;
        seuilOpt.ifPresent(seuil -> verifierSeuilSimple(valeur, seuil, nom, unite, alertes));
    }

    private void verifierSeuilSimple(Double valeur, Threshold seuil,
                                     String nom, String unite, List<String> alertes) {
        if (valeur < seuil.getMinValue())
            alertes.add(String.format("%s trop basse/faible: %.2f %s (min: %.1f %s)",
                    nom, valeur, unite, seuil.getMinValue(), unite));
        else if (valeur > seuil.getMaxValue())
            alertes.add(String.format("%s trop élevée: %.2f %s (max: %.1f %s)",
                    nom, valeur, unite, seuil.getMaxValue(), unite));
    }

    // ════════════════════════════════════════════════
    //  REQUÊTES LECTURE
    // ════════════════════════════════════════════════

    public List<MesureResponse> getMesuresByHangar(Long hangarId) {
        return mesureRepository.findByHangarIdOrderByTimestampDesc(hangarId)
                .stream().map(MesureResponse::fromEntity).toList();
    }

    public MesureResponse getDerniereMesure(Long hangarId) {
        Mesure mesure = mesureRepository.findFirstByHangarIdOrderByTimestampDesc(hangarId);
        if (mesure == null)
            throw new RuntimeException("Aucune mesure pour le hangar: " + hangarId);
        return MesureResponse.fromEntity(mesure);
    }

    public List<MesureResponse> getMesuresPeriode(Long hangarId,
                                                   LocalDateTime debut,
                                                   LocalDateTime fin) {
        return mesureRepository
                .findByHangarIdAndTimestampBetweenOrderByTimestampDesc(hangarId, debut, fin)
                .stream().map(MesureResponse::fromEntity).toList();
    }
}