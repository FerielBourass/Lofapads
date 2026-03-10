package com.lofapads.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mesure")
public class Mesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private Double humidite;

    @Column(nullable = false)
    private Double luminosite;
    
    @Column(nullable = false)
    private Double qualiteAir;

    @Column(name = "thi", nullable = false)
    private Double thi;
    
    @Column (nullable = false)
    private Double niveauEau;
    
    @Column(nullable = false)
    private Double debitEau; 

    @Enumerated(EnumType.STRING)
    @Column(name = "niveau_stress", nullable = false, length = 20)
    private NiveauStress niveauStress;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "alerte_declenchee")
    private Boolean alerteDeclenchee = false;

    @Column(name = "message_alerte", length = 1000)
    private String messageAlerte;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hangar_id", nullable = false)
    private Hangar hangar;

    public Mesure() {}

    public enum NiveauStress {
        OPTIMAL, MODERE, SEVERE
    }

    // Builder pattern manuel
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Double temperature;
        private Double humidite;
        private Double luminosite;
        private Double  qualiteAir;
        private Double thi;
        private Double niveauEau;   // HC-SR04 — colonne : niveau_eau
        private Double debitEau;  
        private NiveauStress niveauStress;
        private LocalDateTime timestamp;
        private Boolean alerteDeclenchee = false;
        private String messageAlerte;
        private Hangar hangar;

        public Builder temperature(Double temperature) { this.temperature = temperature; return this; }
        public Builder humidite(Double humidite) { this.humidite = humidite; return this; }
        public Builder  niveauEau(Double  niveauEau) { this.niveauEau =  niveauEau; return this; }
        public Builder  qualiteAir(Double  qualiteAir) { this. qualiteAir =  qualiteAir; return this; }
        public Builder luminosite(Double luminosite) { this.luminosite = luminosite; return this; }
        public Builder  debitEau(Double  debitEau) { this.debitEau =  debitEau; return this; }
        public Builder thi(Double thi) { this.thi = thi; return this; }
        public Builder niveauStress(NiveauStress niveauStress) { this.niveauStress = niveauStress; return this; }
        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder alerteDeclenchee(Boolean alerteDeclenchee) { this.alerteDeclenchee = alerteDeclenchee; return this; }
        public Builder messageAlerte(String messageAlerte) { this.messageAlerte = messageAlerte; return this; }
        public Builder hangar(Hangar hangar) { this.hangar = hangar; return this; }

        public Mesure build() {
            Mesure m = new Mesure();
            m.temperature = this.temperature; m.humidite = this.humidite;
            m.luminosite = this.luminosite; m.thi = this.thi;
            m.qualiteAir = this. qualiteAir;
            m.debitEau = this.debitEau;
            m.niveauEau =this.niveauEau;
            m.niveauStress = this.niveauStress; m.timestamp = this.timestamp;
            m.alerteDeclenchee = this.alerteDeclenchee; m.messageAlerte = this.messageAlerte;
            m.hangar = this.hangar;
            return m;
        }
    }

    // Getters
    public Long getId() { return id; }
    public Double getTemperature() { return temperature; }
    public Double getHumidite() { return humidite; }
    public Double getQualiteAir() { return  qualiteAir; }
    public Double getLuminosite() { return luminosite; }
    public Double getNiveauEau() {return niveauEau;}
    public Double getDebitEau() {return debitEau;}
    public Double getThi() { return thi; }
    public NiveauStress getNiveauStress() { return niveauStress; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Boolean getAlerteDeclenchee() { return alerteDeclenchee; }
    public String getMessageAlerte() { return messageAlerte; }
    public Hangar getHangar() { return hangar; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setHumidite(Double humidite) { this.humidite = humidite; }
    public void setQualiteAir(Double qualiteAir) { this.qualiteAir =  qualiteAir; }
    public void setLuminosite(Double luminosite) { this.luminosite = luminosite; }
    public void setNiveauEau(Double niveauEau) {this.niveauEau= niveauEau;}
    public void setDebitEau(Double debitEau) {this.debitEau = debitEau ;}
    public void setThi(Double thi) { this.thi = thi; }
    public void setNiveauStress(NiveauStress niveauStress) { this.niveauStress = niveauStress; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setAlerteDeclenchee(Boolean alerteDeclenchee) { this.alerteDeclenchee = alerteDeclenchee; }
    public void setMessageAlerte(String messageAlerte) { this.messageAlerte = messageAlerte; }
    public void setHangar(Hangar hangar) { this.hangar = hangar; }
}
