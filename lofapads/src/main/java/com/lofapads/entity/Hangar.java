package com.lofapads.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hangar")
public class Hangar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 200)
    private String localisation;

    @Column
    private Integer capacite;

    @Column(length = 500)
    private String description;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agriculteur_id", nullable = false)
    private Agriculteur agriculteur;

    @JsonIgnore
    @OneToMany(mappedBy = "hangar", cascade = CascadeType.ALL,
               orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Mesure> mesures = new ArrayList<>();

    public Hangar() {}

    // Builder pattern manuel
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nom;
        private String localisation;
        private Integer capacite;
        private String description;
        private Agriculteur agriculteur;

        public Builder nom(String nom) { this.nom = nom; return this; }
        public Builder localisation(String localisation) { this.localisation = localisation; return this; }
        public Builder capacite(Integer capacite) { this.capacite = capacite; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder agriculteur(Agriculteur agriculteur) { this.agriculteur = agriculteur; return this; }

        public Hangar build() {
            Hangar h = new Hangar();
            h.nom = this.nom; h.localisation = this.localisation;
            h.capacite = this.capacite; h.description = this.description;
            h.agriculteur = this.agriculteur;
            return h;
        }
    }

    // Getters
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getLocalisation() { return localisation; }
    public Integer getCapacite() { return capacite; }
    public String getDescription() { return description; }
    public Agriculteur getAgriculteur() { return agriculteur; }
    public List<Mesure> getMesures() { return mesures; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }
    public void setCapacite(Integer capacite) { this.capacite = capacite; }
    public void setDescription(String description) { this.description = description; }
    public void setAgriculteur(Agriculteur agriculteur) { this.agriculteur = agriculteur; }
    public void setMesures(List<Mesure> mesures) { this.mesures = mesures; }
}
