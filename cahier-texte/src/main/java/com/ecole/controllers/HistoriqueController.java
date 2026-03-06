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
    private Utilisateur currentProf; // <--- On garde le prof en mémoire pour rafraîchir

    public void initData(Utilisateur prof) {
        this.currentProf = prof; // On stocke le prof
        
        // Configuration des colonnes
        colCours.setCellValueFactory(new PropertyValueFactory<>("nomCours"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colContenu.setCellValueFactory(new PropertyValueFactory<>("contenu"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        refreshTable(); // On appelle la méthode de remplissage
    }

    // --- CETTE MÉTHODE ENLÈVE LA LIGNE ROUGE ---
    private void refreshTable() {
        if (currentProf != null) {
            tableSeances.setItems(FXCollections.observableArrayList(seanceDAO.getSeancesByEnseignant(currentProf.getId())));
        }
    }

    @FXML
    private void handleDeleteSeance() {
        Seance selected = tableSeances.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une séance !").show();
            return;
        }

        // On ne peut supprimer que si c'est encore "EN_ATTENTE"
        if (!selected.getStatut().equals("EN_ATTENTE")) {
            new Alert(Alert.AlertType.ERROR, "Impossible de supprimer une séance déjà validée ou rejetée !").show();
            return;
        }

        // Confirmation
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment supprimer cette séance ?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                if (seanceDAO.deleteSeance(selected.getId())) {
                    refreshTable(); // Rafraîchissement automatique
                    System.out.println("Séance supprimée.");
                }
            }
        });
    }
}