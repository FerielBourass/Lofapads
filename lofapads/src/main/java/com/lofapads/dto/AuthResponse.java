package com.lofapads.dto;

import com.lofapads.entity.Role;

public class AuthResponse {

    private String token;
    private String type;
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    private Long expiresIn;

    // Builder pattern manuel
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String token;
        private String type;
        private Long id;
        private String nom;
        private String prenom;
        private String email;
        private Role role;
        private Long expiresIn;

        public Builder token(String token) { this.token = token; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder id(Long id) { this.id = id; return this; }
        public Builder nom(String nom) { this.nom = nom; return this; }
        public Builder prenom(String prenom) { this.prenom = prenom; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder role(Role role) { this.role = role; return this; }
        public Builder expiresIn(Long expiresIn) { this.expiresIn = expiresIn; return this; }

        public AuthResponse build() {
            AuthResponse r = new AuthResponse();
            r.token = this.token; r.type = this.type; r.id = this.id;
            r.nom = this.nom; r.prenom = this.prenom; r.email = this.email;
            r.role = this.role; r.expiresIn = this.expiresIn;
            return r;
        }
    }

    // Getters
    public String getToken() { return token; }
    public String getType() { return type; }
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public Long getExpiresIn() { return expiresIn; }

    // Setters
    public void setToken(String token) { this.token = token; }
    public void setType(String type) { this.type = type; }
    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(Role role) { this.role = role; }
    public void setExpiresIn(Long expiresIn) { this.expiresIn = expiresIn; }
}
