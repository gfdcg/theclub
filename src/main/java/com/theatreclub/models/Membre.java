package com.theatreclub.models;

public class Membre {

    private String nom;
    private String role;
    private String telephone;
    private String email;

    public Membre(String nom, String role, String telephone, String email) {
        this.nom = nom;
        this.role = role;
        this.telephone = telephone;
        this.email = email;
    }

    public String getNom() { return nom; }
    public String getRole() { return role; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
}
