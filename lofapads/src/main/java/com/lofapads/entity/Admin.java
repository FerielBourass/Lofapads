package com.lofapads.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin")
@DiscriminatorValue("ADMIN")
public class Admin extends BaseEntity {

    @Column(name = "niveau_acces")
    private Integer niveauAcces;

    @Column(name = "departement", length = 100)
    private String departement;

    public Admin() { super(); }

    public Integer getNiveauAcces() { return niveauAcces; }
    public void setNiveauAcces(Integer niveauAcces) { this.niveauAcces = niveauAcces; }
    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }
}
