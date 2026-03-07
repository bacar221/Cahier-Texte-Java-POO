package com.ecole.models;

public class Cours {
    private int id;
    private String nomCours;
    private String nomEnseignant;

    // Constructeur n°1 : Avec 3 paramètres (Pour le Chef de département)
    public Cours(int id, String nomCours, String nomEnseignant) {
        this.id = id;
        this.nomCours = nomCours;
        this.nomEnseignant = nomEnseignant;
    }

    // Constructeur n°2 : Avec 2 paramètres (Pour la vue de l'Enseignant)
    // --- AJOUTE CE BLOC ICI ---
    public Cours(int id, String nomCours) {
        this.id = id;
        this.nomCours = nomCours;
        this.nomEnseignant = ""; // On met du texte vide par défaut
    }
    // --------------------------

    public int getId() { return id; }
    public String getNomCours() { return nomCours; }
    public String getNomEnseignant() { return nomEnseignant; }

    @Override
    public String toString() { return nomCours; }
}