package com.ecole.models;
public abstract class Utilisateur {
    protected int id;
    protected String nom, prenom, email, role;
    public Utilisateur(int id, String nom, String prenom, String email, String role) {
        this.id = id; 
        this.nom = nom; 
        this.prenom = prenom; 
        this.email = email; 
        this.role = role;
    }
    
    @Override
    public String toString() {
        return prenom + " " + nom; // C'est ce qui sera affiché dans le menu déroulant
    }
    
    public int getId() {
    return id;
}
    public String getNomComplet() { return prenom + " " + nom; }
    public String getRole() { return role; }
}