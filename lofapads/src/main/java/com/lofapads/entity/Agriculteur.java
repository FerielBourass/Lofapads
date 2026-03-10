package com.lofapads.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agriculteur")
@DiscriminatorValue("AGRICULTEUR")
public class Agriculteur extends BaseEntity {

    @OneToMany(mappedBy = "agriculteur", cascade = CascadeType.ALL,
               orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Hangar> hangars = new ArrayList<>();

    @OneToMany(mappedBy = "agriculteur", cascade = CascadeType.ALL,
               orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Threshold> thresholds = new ArrayList<>();

    public Agriculteur() { super(); }

    public List<Hangar> getHangars() { return hangars; }
    public void setHangars(List<Hangar> hangars) { this.hangars = hangars; }
    public List<Threshold> getThresholds() { return thresholds; }
    public void setThresholds(List<Threshold> thresholds) { this.thresholds = thresholds; }

    public void addHangar(Hangar hangar) {
        hangars.add(hangar);
        hangar.setAgriculteur(this);
    }

    public void removeHangar(Hangar hangar) {
        hangars.remove(hangar);
        hangar.setAgriculteur(null);
    }
}
