package com.ecole.controllers;

import com.ecole.dao.SeanceDAO;
import com.ecole.models.Seance;
import com.ecole.models.Utilisateur;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class HistoriqueController {
    @FXML private TableView<Seance> tableSeances;
    @FXML private TableColumn<Seance, String> colCours, colContenu, colStatut;
    @FXML private TableColumn<Seance, LocalDate> colDate;
    @FXML private TableColumn<Seance, Integer> colDuree;

    private SeanceDAO seanceDAO = new SeanceDAO();

    public void initData(Utilisateur prof) {
        // Lier les colonnes aux attributs de la classe Seance
        colCours.setCellValueFactory(new PropertyValueFactory<>("nomCours"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colContenu.setCellValueFactory(new PropertyValueFactory<>("contenu"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // Charger les données
        tableSeances.setItems(FXCollections.observableArrayList(seanceDAO.getSeancesByEnseignant(prof.getId())));
    }
}