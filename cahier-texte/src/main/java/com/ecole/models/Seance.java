package com.ecole.models;

import java.time.LocalDate;

public class Seance {
    private int id;
    private String nomCours;
    private LocalDate date;
    private int duree;
    private String contenu;
    private String statut;
    private String commentaireRejet;

    public Seance(int id, String nomCours, LocalDate date, int duree, String contenu, String statut, String commentaireRejet) {
        this.id = id;
        this.nomCours = nomCours;
        this.date = date;
        this.duree = duree;
        this.contenu = contenu;
        this.statut = statut;
        this.commentaireRejet = commentaireRejet;
    }
    
    public String getCommentaireRejet() { 
    	return commentaireRejet;
    	
    }

    // Getters (Indispensables pour le TableView)
    public int getId() { 
        return id; 
    }
    public String getNomCours() { 
        return nomCours; 
    }
    public LocalDate getDate() { 
        return date; 
    }
    public int getDuree() { 
        return duree; 
    }
    public String getContenu() { 
        return contenu; 
    }
    public String getStatut() { 
        return statut;
     }
}