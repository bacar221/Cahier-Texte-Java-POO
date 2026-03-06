package com.ecole.controllers;

import java.util.List;

import com.ecole.dao.UserDAO;
import com.ecole.models.Utilisateur;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class AdminController {
    @FXML private TextField nomField, prenomField, emailField;
    @FXML private PasswordField passField;
    @FXML private ComboBox<String> roleCombo;
    @FXML private Label statusLabel;
    @FXML private TextField nomCoursField;
    @FXML private ComboBox<Utilisateur> comboProfs;
    

    private UserDAO userDao = new UserDAO();
    private com.ecole.dao.CoursDAO coursDAO = new com.ecole.dao.CoursDAO(); 

    @FXML
    public void initialize() {
        // On remplit le combo avec les rôles possibles
        roleCombo.getItems().addAll("ENSEIGNANT", "RESPONSABLE", "CHEF");
     // 2. Charger les professeurs pour l'assignation de cours
        chargerListeProfs();
    }
    
    public void chargerListeProfs() {
        // On récupère la liste depuis le DAO
        List<Utilisateur> profs = userDao.getEnseignants();
        
        // On vide et on remplit le ComboBox
        comboProfs.getItems().clear();
        comboProfs.getItems().addAll(profs);
        
        System.out.println("DEBUG: " + profs.size() + " profs chargés dans le menu.");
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
    
    @FXML
    private void handleCreateCourse() {
        String nom = nomCoursField.getText();
        Utilisateur prof = comboProfs.getValue();
        if (nom.isEmpty() || prof == null) return;

        // Ajoute une méthode createCours(nom, idProf) dans CoursDAO
        boolean success = coursDAO.createCours(nom, prof.getId());
        if (success) {
            new Alert(Alert.AlertType.INFORMATION, "Cours assigné avec succès !").show();
        }
    }
}