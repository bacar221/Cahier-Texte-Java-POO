package com.ecole.controllers;

import com.ecole.dao.CoursDAO;
import com.ecole.models.Cours;
import com.ecole.models.Utilisateur;
import com.ecole.utils.Database;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.*;
import java.util.List;

public class SeanceController {
    @FXML private ComboBox<Cours> comboCours;
    @FXML private DatePicker datePicker;
    @FXML private TextField dureeField;
    @FXML private TextArea contenuArea;

    private CoursDAO coursDAO = new CoursDAO();

    public void initData(Utilisateur prof) {
        // 1. Récupération des données
        List<Cours> listeRecuperee = coursDAO.getCoursByEnseignant(prof.getId());
        
        System.out.println("DEBUG : Nombre de cours pour " + prof.getNomComplet() + " = " + listeRecuperee.size());

        // 2. Transformation en liste observable (Indispensable pour JavaFX)
        ObservableList<Cours> options = FXCollections.observableArrayList(listeRecuperee);
        
        // 3. Liaison avec le ComboBox
        comboCours.setItems(options);

        // 4. Forcer l'affichage
        if (!options.isEmpty()) {
            comboCours.getSelectionModel().selectFirst();
            System.out.println("DEBUG : Premier cours sélectionné : " + comboCours.getSelectionModel().getSelectedItem().getNomCours());
        }
    }

    @FXML
    private void saveSeance() {
        if (comboCours.getValue() == null || datePicker.getValue() == null) {
            System.out.println("Erreur : Formulaire incomplet");
            return;
        }

        String sql = "INSERT INTO seances (id_cours, date_seance, duree, contenu, statut) VALUES (?, ?, ?, ?, 'EN_ATTENTE')";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, comboCours.getValue().getId());
            stmt.setDate(2, Date.valueOf(datePicker.getValue()));
            stmt.setInt(3, Integer.parseInt(dureeField.getText()));
            stmt.setString(4, contenuArea.getText());
            
            stmt.executeUpdate();
            System.out.println("Séance enregistrée avec succès !");
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Séance enregistrée !");
            alert.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}