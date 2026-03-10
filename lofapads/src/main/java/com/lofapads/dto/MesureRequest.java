package com.lofapads.dto;

import jakarta.validation.constraints.NotNull;

public class MesureRequest {

    @NotNull(message = "L'ID du hangar est obligatoire")
    private Long hangarId;

    @NotNull(message = "La température est obligatoire")
    private Double temperature;

    @NotNull(message = "L'humidité est obligatoire")
    private Double humidite;

    @NotNull(message = "La luminosité est obligatoire")
    private Double luminosite;
    
    @NotNull
    private Double niveauEau ;
    
    @NotNull
    private Double debitEau;
    
    @NotNull 
    private Double qualiteAir;
    
    
    

    private String deviceId;

    // Constructeurs
    public MesureRequest() {}

    // Getters
    public Long getHangarId() { return hangarId; }
    public Double getTemperature() { return temperature; }
    public Double getHumidite() { return humidite; }
    public Double getLuminosite() { return luminosite; }
    public Double getDebitEau() { return debitEau;}
    public Double getNiveauEau() {return niveauEau;}
    public Double getQualiteAir() {return qualiteAir ;}
    public String getDeviceId() { return deviceId; }

    // Setters
    public void setHangarId(Long hangarId) { this.hangarId = hangarId; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setHumidite(Double humidite) { this.humidite = humidite; }
    public void setLuminosite(Double luminosite) { this.luminosite = luminosite; }
    public void setQualiteAir(Double qualiteAir) {this.qualiteAir = qualiteAir;}
    public void setDebitEau(Double debitEau) {this.debitEau = debitEau ;}
    public void setNiveauEau(Double niveauEau) {this.niveauEau = niveauEau ;}
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
}
