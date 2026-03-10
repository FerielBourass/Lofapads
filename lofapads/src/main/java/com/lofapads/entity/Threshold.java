package com.lofapads.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "threshold",
       uniqueConstraints = @UniqueConstraint(
           columnNames = {"agriculteur_id", "parametre"},
           name = "uk_threshold_agriculteur_parametre"))
public class Threshold {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "parametre", nullable = false, length = 20)
    private TypeParametre parametre;

    @Column(name = "min_value", nullable = false)
    private Double minValue;

    @Column(name = "max_value", nullable = false)
    private Double maxValue;

    @Column(name = "description", length = 200)
    private String description;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agriculteur_id", nullable = false)
    private Agriculteur agriculteur;

    public Threshold() {}

    public enum TypeParametre {
        TEMPERATURE, HUMIDITE, LUMINOSITE, THI , QUALITE_AIR, NIVEAU_EAU, DEBIT_EAU
    }

    // Getters
    public Long getId() { return id; }
    public TypeParametre getParametre() { return parametre; }
    public Double getMinValue() { return minValue; }
    public Double getMaxValue() { return maxValue; }
    public String getDescription() { return description; }
    public Agriculteur getAgriculteur() { return agriculteur; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setParametre(TypeParametre parametre) { this.parametre = parametre; }
    public void setMinValue(Double minValue) { this.minValue = minValue; }
    public void setMaxValue(Double maxValue) { this.maxValue = maxValue; }
    public void setDescription(String description) { this.description = description; }
    public void setAgriculteur(Agriculteur agriculteur) { this.agriculteur = agriculteur; }
}
