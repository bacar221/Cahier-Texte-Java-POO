package com.ecole.controllers;

import com.ecole.dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AdminController {
    @FXML private TextField nomField, prenomField, emailField;
    @FXML private PasswordField passField;
    @FXML private ComboBox<String> roleCombo;
    @FXML private Label statusLabel;

    private UserDAO userDao = new UserDAO();

    @FXML
    public void initialize() {
        // On remplit le combo avec les rôles possibles
        roleCombo.getItems().addAll("ENSEIGNANT", "RESPONSABLE", "CHEF");
    }

    @FXML
    private void handleCreateUser() {
        boolean success = userDao.createUser(
            nomField.getText(), prenomField.getText(), 
            emailField.getText(), passField.getText(), 
            roleCombo.getValue()
        );

        if (success) {
            statusLabel.setText("Utilisateur créé avec succès !");
            statusLabel.setStyle("-fx-text-fill: green;");
            // Effacer les champs
            nomField.clear(); prenomField.clear(); emailField.clear(); passField.clear();
        } else {
            statusLabel.setText("Erreur lors de la création.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
}