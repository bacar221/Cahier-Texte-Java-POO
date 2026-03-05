package com.ecole.controllers;

import com.ecole.dao.SeanceDAO;
import com.ecole.models.Seance;
import com.ecole.utils.Database;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.*;

public class ValidationController {
    @FXML private TableView<Seance> tableValidation;
    @FXML private TableColumn<Seance, String> colCours, colContenu;
    @FXML private TableColumn<Seance, Object> colDate;
    @FXML private TextField commentField;

    private SeanceDAO seanceDAO = new SeanceDAO();

    public void initData() {
        colCours.setCellValueFactory(new PropertyValueFactory<>("nomCours"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colContenu.setCellValueFactory(new PropertyValueFactory<>("contenu"));

        refreshTable();
    }

    private void refreshTable() {
        // On ne récupère que les séances 'EN_ATTENTE' (tu peux ajouter une méthode dans SeanceDAO pour ça)
        // Pour simplifier, on recharge tout ce qui est en attente
        tableValidation.setItems(FXCollections.observableArrayList(seanceDAO.getAllPendingSeances()));
    }

    @FXML
    private void handleApprove() {
        updateStatus("VALIDE", "");
    }

    @FXML
    private void handleReject() {
        if (commentField.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Veuillez saisir un commentaire de rejet !").show();
            return;
        }
        updateStatus("REJETE", commentField.getText());
    }

    private void updateStatus(String newStatus, String comment) {
        Seance selected = tableValidation.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        String sql = "UPDATE seances SET statut = ?, commentaire_rejet = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setString(2, comment);
            stmt.setInt(3, selected.getId());
            stmt.executeUpdate();
            
            refreshTable(); // On rafraîchit le tableau
            commentField.clear();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}