package com.lofapads.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class HangarRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String localisation;
    private Integer capacite;
    private String description;

    @NotNull(message = "L'ID de l'agriculteur est obligatoire")
    private Long agriculteurId;

    // Constructeurs
    public HangarRequest() {}

    // Getters
    public String getNom() { return nom; }
    public String getLocalisation() { return localisation; }
    public Integer getCapacite() { return capacite; }
    public String getDescription() { return description; }
    public Long getAgriculteurId() { return agriculteurId; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }
    public void setCapacite(Integer capacite) { this.capacite = capacite; }
    public void setDescription(String description) { this.description = description; }
    public void setAgriculteurId(Long agriculteurId) { this.agriculteurId = agriculteurId; }
}
