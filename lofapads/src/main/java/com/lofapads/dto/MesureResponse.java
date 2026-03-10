package com.lofapads.dto;

import com.lofapads.entity.Mesure;
import java.time.LocalDateTime;

public class MesureResponse {

    private Long id;
    private Long hangarId;
    private String hangarNom;
    private Double temperature;
    private Double humidite;
    private Double luminosite;
    private Double niveauEau;
    private Double qualiteAir;
    private Double debitEau; 
    private Double thi;
    private Mesure.NiveauStress niveauStress;
    private LocalDateTime timestamp;
    private Boolean alerteDeclenchee;
    private String messageAlerte;

    // Builder pattern manuel
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long hangarId;
        private String hangarNom;
        private Double temperature;
        private Double humidite;
        private Double luminosite;
        private Double niveauEau;
        private Double qualiteAir;
        private Double debitEau; 
        private Double thi;
        private Mesure.NiveauStress niveauStress;
        private LocalDateTime timestamp;
        private Boolean alerteDeclenchee;
        private String messageAlerte;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder hangarId(Long hangarId) { this.hangarId = hangarId; return this; }
        public Builder hangarNom(String hangarNom) { this.hangarNom = hangarNom; return this; }
        public Builder temperature(Double temperature) { this.temperature = temperature; return this; }
        public Builder humidite(Double humidite) { this.humidite = humidite; return this; }
        public Builder luminosite(Double luminosite) { this.luminosite = luminosite; return this; }
        public Builder niveauEau(Double niveauEau) {this.niveauEau = niveauEau; return this;}
        public Builder qualiteAir(Double qualiteAir) {this.qualiteAir = qualiteAir; return this;}
        public Builder debitEau(Double debitEau) {this.debitEau = debitEau ; return this;}
        public Builder thi(Double thi) { this.thi = thi; return this; }
        public Builder niveauStress(Mesure.NiveauStress niveauStress) { this.niveauStress = niveauStress; return this; }
        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder alerteDeclenchee(Boolean alerteDeclenchee) { this.alerteDeclenchee = alerteDeclenchee; return this; }
        public Builder messageAlerte(String messageAlerte) { this.messageAlerte = messageAlerte; return this; }

        public MesureResponse build() {
            MesureResponse r = new MesureResponse();
            r.id = this.id; r.hangarId = this.hangarId; r.hangarNom = this.hangarNom;
            r.temperature = this.temperature; r.humidite = this.humidite;
            r.niveauEau = this.niveauEau ; r.qualiteAir = this.qualiteAir;
            r.luminosite = this.luminosite; r.thi = this.thi; r.debitEau =this.debitEau;
            r.niveauStress = this.niveauStress; r.timestamp = this.timestamp;
            r.alerteDeclenchee = this.alerteDeclenchee; r.messageAlerte = this.messageAlerte;
            return r;
        }
    }

    // Méthode factory
    public static MesureResponse fromEntity(Mesure mesure) {
        return MesureResponse.builder()
                .id(mesure.getId())
                .hangarId(mesure.getHangar().getId())
                .hangarNom(mesure.getHangar().getNom())
                .temperature(mesure.getTemperature())
                .humidite(mesure.getHumidite())
                .luminosite(mesure.getLuminosite())
                .niveauEau(mesure.getNiveauEau())
                .qualiteAir(mesure.getQualiteAir())
                .debitEau(mesure.getDebitEau())
                .thi(mesure.getThi())
                .niveauStress(mesure.getNiveauStress())
                .timestamp(mesure.getTimestamp())
                .alerteDeclenchee(mesure.getAlerteDeclenchee())
                .messageAlerte(mesure.getMessageAlerte())
                .build();
    }

    // Getters
    public Long getId() { return id; }
    public Long getHangarId() { return hangarId; }
    public String getHangarNom() { return hangarNom; }
    public Double getTemperature() { return temperature; }
    public Double getHumidite() { return humidite; }
    public Double getLuminosite() { return luminosite; }
    public Double getNiveauEau() {return niveauEau;}
    public Double getQualiteAir() {return qualiteAir;}
    public Double getDebitEau() {return debitEau;}
    public Double getThi() { return thi; }
    public Mesure.NiveauStress getNiveauStress() { return niveauStress; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Boolean getAlerteDeclenchee() { return alerteDeclenchee; }
    public String getMessageAlerte() { return messageAlerte; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setHangarId(Long hangarId) { this.hangarId = hangarId; }
    public void setHangarNom(String hangarNom) { this.hangarNom = hangarNom; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setHumidite(Double humidite) { this.humidite = humidite; }
    public void setLuminosite(Double luminosite) { this.luminosite = luminosite; }
    public void setNiveauEau(Double niveauEau) {this.niveauEau = niveauEau ;}
    public void setQualiteAir(Double qualiteAir) {this.qualiteAir =qualiteAir;}
    public void setDebitEau(Double debitEau) {this.debitEau =debitEau ;}
    public void setThi(Double thi) { this.thi = thi; }
    public void setNiveauStress(Mesure.NiveauStress niveauStress) { this.niveauStress = niveauStress; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setAlerteDeclenchee(Boolean alerteDeclenchee) { this.alerteDeclenchee = alerteDeclenchee; }
    public void setMessageAlerte(String messageAlerte) { this.messageAlerte = messageAlerte; }
}
