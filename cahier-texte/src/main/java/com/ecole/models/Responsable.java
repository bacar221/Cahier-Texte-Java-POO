package com.ecole.models;

public class Responsable extends Utilisateur {
    public Responsable(int id, String nom, String prenom, String email, boolean estValide) {
        // On passe "RESPONSABLE" comme rôle et la valeur de estValide au parent
        super(id, nom, prenom, email, "RESPONSABLE", estValide);
    }
}