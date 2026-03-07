package com.ecole.models;

public class Enseignant extends Utilisateur {
    // Ajoute "boolean estValide" ici et passe-le au super()
    public Enseignant(int id, String nom, String prenom, String email, boolean estValide) {
        super(id, nom, prenom, email, "ENSEIGNANT", estValide);
    }
}