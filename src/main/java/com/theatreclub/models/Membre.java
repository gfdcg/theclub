package com.theatreclub.models;

public class Membre {

    private int id;                 // ✅ important pour réservation
    private String nom;
    private String role;
    private String telephone;
    private String email;

    // ✅ Constructeur vide (utile pour DAO / TableView)
    public Membre() {}

    // ✅ Constructeur sans id (pour ajouter un membre depuis le formulaire)
    public Membre(String nom, String role, String telephone, String email) {
        this.nom = nom;
        this.role = role;
        this.telephone = telephone;
        this.email = email;
    }

    // ✅ Constructeur avec id (quand on lit depuis MySQL)
    public Membre(int id, String nom, String role, String telephone, String email) {
        this.id = id;
        this.nom = nom;
        this.role = role;
        this.telephone = telephone;
        this.email = email;
    }

    // ✅ getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // ✅ bonus: affichage propre dans ComboBox (Reservation)
    @Override
    public String toString() {
        return nom;
    }
}