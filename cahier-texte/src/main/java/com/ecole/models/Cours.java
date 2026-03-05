package com.ecole.models;

public class Cours {
    private int id;
    private String nomCours;

    public Cours(int id, String nomCours) {
        this.id = id;
        this.nomCours = nomCours;
    }

    public int getId() { return id; }
    public String getNomCours() { return nomCours; }

    // --- CETTE MÉTHODE EST OBLIGATOIRE POUR LE COMBOBOX ---
    @Override
    public String toString() {
        return nomCours; // C'est ce qui sera affiché dans la liste
    }
}