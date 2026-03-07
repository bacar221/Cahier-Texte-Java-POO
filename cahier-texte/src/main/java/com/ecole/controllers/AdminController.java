package com.ecole.controllers;

import com.ecole.dao.UserDAO;
import com.ecole.dao.CoursDAO;
import com.ecole.models.Utilisateur;
import com.ecole.models.Cours;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminController {
    // Champs FXML
    @FXML private TextField nomField, prenomField, emailField, nomCoursField;
    @FXML private PasswordField passField;
    @FXML private ComboBox<String> roleCombo;
    @FXML private ComboBox<Utilisateur> comboProfs;
    @FXML private Label statusLabel;

    // Tableaux
    @FXML private TableView<Utilisateur> tableUsers;
    @FXML private TableColumn<Utilisateur, String> colNom, colEmail, colStatut;

    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours, String> colNomCours, colProfCours;

    private UserDAO userDao = new UserDAO();
    private CoursDAO coursDAO = new CoursDAO();

    @FXML
    public void initialize() {
        roleCombo.getItems().addAll("ENSEIGNANT", "RESPONSABLE");
        
        // Liaison Tableau Utilisateurs
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomComplet"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        
        // Liaison Tableau Cours
        colNomCours.setCellValueFactory(new PropertyValueFactory<>("nomCours"));
        colProfCours.setCellValueFactory(new PropertyValueFactory<>("nomEnseignant"));

        refreshUserTable();
        refreshCoursTable();
        chargerListeProfs();
    }

    private void refreshUserTable() {
        tableUsers.setItems(FXCollections.observableArrayList(userDao.getAllUsers()));
    }

    private void refreshCoursTable() {
        tableCours.setItems(FXCollections.observableArrayList(coursDAO.getAllCoursWithProfs()));
    }

    public void chargerListeProfs() {
        comboProfs.getItems().setAll(userDao.getEnseignants());
    }

    @FXML private void handleCreateUser() { 
        if(userDao.createUser(nomField.getText(), prenomField.getText(), emailField.getText(), passField.getText(), roleCombo.getValue())) {
            refreshUserTable();
            chargerListeProfs();
        }
    }

    @FXML private void handleCreateCourse() {
        if(coursDAO.createCours(nomCoursField.getText(), comboProfs.getValue().getId())) {
            refreshCoursTable();
        }
    }

    @FXML private void handleValidateAccount() {
        Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
        if (selected != null && userDao.validerCompte(selected.getId())) {
            refreshUserTable();
            chargerListeProfs();
        }
    }

    @FXML private void handleDeleteUser() {
        Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
        if (selected != null) {
            userDao.deleteUser(selected.getId());
            refreshUserTable();
        }
    }

    @FXML private void handleDeleteCourse() {
        Cours selected = tableCours.getSelectionModel().getSelectedItem();
        if (selected != null) {
            coursDAO.deleteCours(selected.getId());
            refreshCoursTable();
        }
    }
}