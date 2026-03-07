package com.ecole.controllers;

import java.time.LocalDate;

import com.ecole.dao.SeanceDAO;
import com.ecole.models.Seance;
import com.ecole.models.Utilisateur;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;

public class HistoriqueController {
    @FXML private TableView<Seance> tableSeances;
    @FXML private TableColumn<Seance, String> colCours, colContenu, colStatut;
    @FXML private TableColumn<Seance, LocalDate> colDate;
    @FXML private TableColumn<Seance, Integer> colDuree;
    @FXML private Label rejetLabel;
    @FXML private Label totalHeuresLabel;
    

    // Nouveaux champs pour la modification
    @FXML private DatePicker dateEdit;
    @FXML private TextField dureeEdit, contenuEdit;

    private SeanceDAO seanceDAO = new SeanceDAO();
    private Utilisateur currentProf;

    public void initData(Utilisateur prof) {
        this.currentProf = prof;
        colCours.setCellValueFactory(new PropertyValueFactory<>("nomCours"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDuree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colContenu.setCellValueFactory(new PropertyValueFactory<>("contenu"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        refreshTable();
    }

    // Charger les données de la ligne cliquée dans le formulaire
    @FXML
    private void loadSelection() {
        Seance s = tableSeances.getSelectionModel().getSelectedItem();
        if (s != null) {
            // Remplir les champs pour modification
            dateEdit.setValue(s.getDate());
            dureeEdit.setText(String.valueOf(s.getDuree()));
            contenuEdit.setText(s.getContenu());

            // Gérer l'affichage du motif de rejet
            if ("REJETE".equals(s.getStatut())) {
                rejetLabel.setText("⚠️ Motif du rejet : " + s.getCommentaireRejet());
                rejetLabel.setVisible(true);
                rejetLabel.setManaged(true);
            } else {
                rejetLabel.setVisible(false);
                rejetLabel.setManaged(false);
            }
        }
    }
    @FXML
    private void handleUpdateSeance() {
        Seance s = tableSeances.getSelectionModel().getSelectedItem();
        if (s == null) return;

        if (!s.getStatut().equals("EN_ATTENTE")) {
            new Alert(Alert.AlertType.ERROR, "Impossible de modifier une séance déjà validée !").show();
            return;
        }

        boolean success = seanceDAO.updateSeance(
            s.getId(), 
            dateEdit.getValue(), 
            Integer.parseInt(dureeEdit.getText()), 
            contenuEdit.getText()
        );

        if (success) {
            refreshTable();
            new Alert(Alert.AlertType.INFORMATION, "Séance mise à jour !").show();
        }
    }

    private void refreshTable() {
        if (currentProf != null) {
            tableSeances.setItems(FXCollections.observableArrayList(seanceDAO.getSeancesByEnseignant(currentProf.getId())));
            
            // --- AJOUTE CET APPEL ICI ---
            calculerTotalHeures();
        }
    }
    
    private void calculerTotalHeures() {
        int totalMinutes = 0;

        // On parcourt toutes les séances du tableau
        for (Seance s : tableSeances.getItems()) {
            // On ne compte que celles qui sont validées
            if ("VALIDE".equals(s.getStatut())) {
                totalMinutes += s.getDuree();
            }
        }

        // --- DÉCLARATION DES VARIABLES (C'est le "int" qui manquait) ---
        int heures = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        // Affichage dans le Label (avec une petite sécurité pour le format)
        if (totalHeuresLabel != null) {
            String tempsFormate = String.format("%dh %02dmin", heures, minutes);
            totalHeuresLabel.setText("Cumul heures validées : " + tempsFormate);
        }
    }

    @FXML
    private void handleDeleteSeance() {
        Seance s = tableSeances.getSelectionModel().getSelectedItem();
        if (s != null && seanceDAO.deleteSeance(s.getId())) {
            refreshTable();
        }
    }
}