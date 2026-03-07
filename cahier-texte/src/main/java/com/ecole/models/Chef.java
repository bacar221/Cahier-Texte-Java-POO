package com.ecole.models;

public class Chef extends Utilisateur {
    public Chef(int id, String nom, String prenom, String email, boolean estValide) {
        // On passe "CHEF" comme rôle et la valeur de estValide au parent
        super(id, nom, prenom, email, "CHEF", estValide);
    }
}