package com.ecole.models;

public abstract class Utilisateur {
    protected int id;
    protected String nom, prenom, email, role;
    protected boolean estValide;

    public Utilisateur(int id, String nom, String prenom, String email, String role, boolean estValide) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.role = role;
        this.estValide = estValide; // <--- INITIALISE ICI
    }

    // --- LES GETTERS (Indispensables pour le TableView) ---
    
    public String getStatut() {
        return estValide ? "OUI" : "NON";
    }
    
    public int getId() {
        return id;
    }

    public String getEmail() { // <--- C'est ce qui manquait !
        return email;
    }

    public String getNomComplet() { 
        return prenom + " " + nom; 
    }

    public String getRole() { 
        return role; 
    }
    
    @Override
    public String toString() {
        // C'est ce texte qui apparaîtra dans le menu déroulant (ComboBox)
        return prenom + " " + nom;
    }
}