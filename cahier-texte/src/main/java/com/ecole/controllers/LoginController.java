package com.ecole.controllers;
import com.ecole.dao.UserDAO;
import com.ecole.models.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    private UserDAO userDao = new UserDAO();

    @FXML
    private void handleLogin() {
        Utilisateur user = userDao.login(emailField.getText(), passwordField.getText());
        if (user != null) {
            try {
                // Charger la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/main.fxml"));
                Parent root = loader.load();

                // Envoyer l'utilisateur au nouveau contrôleur
                MainController mainCtrl = loader.getController();
                mainCtrl.setUserInfo(user);

                // Afficher la nouvelle fenêtre
                Stage stage = (Stage) emailField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Tableau de bord - " + user.getRole());
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            errorLabel.setText("Identifiants incorrects !");
        }
    }
}