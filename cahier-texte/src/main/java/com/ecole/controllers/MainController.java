package com.ecole.controllers;

import java.util.List;

import com.ecole.dao.SeanceDAO;
import com.ecole.dao.UserDAO;
import com.ecole.models.Utilisateur;
import com.ecole.utils.PdfGenerator;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainController {
    @FXML private BorderPane mainPane; // On récupère le conteneur principal
    @FXML private Label nameLabel, roleLabel;
    @FXML private Label welcomeMessage; // Pour afficher le texte des stats
    @FXML private Button btnGestionUsers, btnMesCours, btnValider;
    @FXML private Button btnHistorique;
    @FXML private Button btnPdf;
    @FXML private Button btnAccueil;

    // Variable pour garder l'utilisateur en mémoire dans cette fenêtre
    private Utilisateur currentUser; 
    private UserDAO userDao = new UserDAO(); // Pour compter les utilisateurs
    private SeanceDAO seanceDAO = new SeanceDAO(); // Pour compter les séances
    
    public void setUserInfo(Utilisateur user) {
        this.currentUser = user; // On stocke l'utilisateur connecté
        
        nameLabel.setText(user.getNomComplet());
        roleLabel.setText(user.getRole());
        System.out.println("ID de l'utilisateur connecté : " + user.getId());

        btnGestionUsers.setVisible(false);
        btnMesCours.setVisible(false);
        btnValider.setVisible(false);
        btnHistorique.setVisible(false);
        
     // Dans setUserInfo du MainController
        if (user.getRole().equals("CHEF")) {
            btnGestionUsers.setVisible(true);
            btnPdf.setVisible(true);
            showDashboard(); // <--- Affiche les stats dès qu'il rentre dans l'appli !
        }

        // Affichage des boutons selon le rôle
        if (user.getRole().equals("CHEF")) {
            btnGestionUsers.setVisible(true);
            btnGestionUsers.setManaged(true);
            btnPdf.setVisible(true);
            btnPdf.setManaged(true);
        } else if (user.getRole().equals("ENSEIGNANT")) {
            btnMesCours.setVisible(true);
            btnMesCours.setManaged(true);
            btnHistorique.setVisible(true);
            btnHistorique.setManaged(true); 
        } else if (user.getRole().equals("RESPONSABLE")) {
            btnValider.setVisible(true);
            btnValider.setManaged(true);
        }
    }
    
    @FXML
    private void handleShowAccueil() {
        // 1. Créer un conteneur VBox pour le centre
        VBox homeBox = new VBox(20);
        homeBox.setAlignment(javafx.geometry.Pos.CENTER);
        homeBox.setStyle("-fx-background-color: white;");

        // 2. Créer le titre
        Label titleLabel = new Label("Bienvenue dans votre Cahier de Texte Numérique");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-text-fill: #2c3e50;");

        // 3. Créer le label des statistiques
        Label statsLabel = new Label();
        
        // On récupère les données en temps réel
        int totalUsers = userDao.countUsers();
        int valides = seanceDAO.countSeancesByStatut("VALIDE");
        
        // On adapte le message selon le rôle
        if (currentUser.getRole().equals("CHEF")) {
            statsLabel.setText("Statistiques globales :\n\n" +
                               "• " + totalUsers + " Utilisateurs enregistrés\n" +
                               "• " + valides + " Séances validées dans le système");
        } else {
            statsLabel.setText("Sélectionnez une option dans le menu à gauche pour commencer votre travail.");
        }
        
        statsLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d; -fx-text-alignment: center;");

        // 4. Ajouter les labels au conteneur
        homeBox.getChildren().addAll(titleLabel, statsLabel);

        // 5. Mettre ce conteneur au centre du BorderPane
        mainPane.setCenter(homeBox);
    }

    @FXML
    private void showMesCours() {
        try {
            System.out.println("Utilisateur actuel : " + currentUser.getNomComplet() + " (ID: " + currentUser.getId() + ")");
            // 1. On charge le fichier FXML de la page "Ajout Séance"
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ajout_seance.fxml"));
            Parent view = loader.load();

            // 2. On récupère le contrôleur de cette nouvelle page
            SeanceController controller = loader.getController();
            
            // 3. IMPORTANT : On donne l'utilisateur actuel au nouveau contrôleur
            // pour qu'il puisse chercher SES cours dans la base de données
            controller.initData(currentUser);

            // 4. On remplace le centre du BorderPane par la nouvelle vue
            mainPane.setCenter(view);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur lors du chargement de la vue : " + e.getMessage());
        }
    }
    
    @FXML
    private void showHistorique() {
    try {
        java.net.URL location = getClass().getResource("/views/historique_seances.fxml");
        if (location == null) {
            System.out.println("ERREUR : Le fichier FXML est introuvable au chemin indiqué !");
            return;
        }
        
        FXMLLoader loader = new FXMLLoader(location);
        Parent view = loader.load();
        
        HistoriqueController ctrl = loader.getController();
        ctrl.initData(currentUser);
        
        mainPane.setCenter(view);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    @FXML
    private void showValidation() {
    try {
        System.out.println("--- Tentative d'ouverture de la Validation ---");
        
        // On vérifie si le fichier existe
        java.net.URL url = getClass().getResource("/views/validation_seances.fxml");
        
        if (url == null) {
            System.out.println("ERREUR : Le fichier '/views/validation_seances.fxml' est INTROUVABLE !");
            System.out.println("Vérifie le nom du fichier dans le dossier resources/views/");
            return;
        }

        FXMLLoader loader = new FXMLLoader(url);
        Parent view = loader.load();
        
        ValidationController ctrl = loader.getController();
        if (ctrl == null) {
            System.out.println("ERREUR : Le controller 'ValidationController' n'est pas lié au FXML !");
            return;
        }

        ctrl.initData();
        mainPane.setCenter(view);
        System.out.println("--- Validation affichée avec SUCCÈS ---");

    } catch (Exception e) {
        System.out.println("ERREUR CRITIQUE : " + e.getMessage());
        e.printStackTrace();
    }
}
    public void afficherStats1() {
        // On récupère les chiffres depuis la base de données
        int nbUsers = userDao.countUsers();
        int nbSeances = seanceDAO.countValidatedSeances();
        
        // On met à jour le texte à l'écran
        welcomeMessage.setText("Statistiques globales : " + nbUsers + 
                               " utilisateurs enregistrés et " + nbSeances + 
                               " séances validées dans le système.");
    }
    
    @FXML
    private void handleGeneratePdf() {
    try {
        // Comme on a l'import en haut, on peut écrire juste SeanceDAO au lieu de com.ecole.dao.SeanceDAO
        SeanceDAO dao = new SeanceDAO();
        List<com.ecole.models.Seance> liste = dao.getAllValidatedSeances();
        
        if (liste.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Aucune séance validée à exporter !").show();
            return;
        }

        // Ici aussi, on utilise le nom court grâce à l'import
        PdfGenerator.genererFiche(liste, "Fiche_Suivi_Pedagogique.pdf");

        new Alert(Alert.AlertType.INFORMATION, "PDF généré avec succès !").show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    
 // Dans une méthode afficherStats()
    public void afficherStats() {
        // Requêtes SQL simples : 
        // SELECT COUNT(*) FROM utilisateurs
        // SELECT COUNT(*) FROM seances WHERE statut='VALIDE'
        int nbUsers = userDao.countUsers();
        int nbSeances = seanceDAO.countValidatedSeances();
        
        // Affiche ces chiffres dans des labels sur ton écran d'accueil
        welcomeMessage.setText("Le système compte actuellement " + nbUsers + 
                               " utilisateurs et " + nbSeances + " séances validées.");
    }
    
    
    @FXML
    private void showDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/dashboard.fxml"));
            Parent view = loader.load();
            
            DashboardController ctrl = loader.getController();
            ctrl.initData(); // Charge les chiffres
            
            mainPane.setCenter(view);
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    
    @FXML
    private void showGestionUsers() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/gestion_utilisateurs.fxml"));
        Parent view = loader.load();
        mainPane.setCenter(view);
    } catch (Exception e) { e.printStackTrace(); }
}

    @FXML
    private void handleLogout() {
        try {
            // 1. Charger le fichier FXML du Login
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/login.fxml"));
            Parent root = loader.load();

            // 2. Récupérer la fenêtre actuelle (Stage)
            Stage stage = (Stage) mainPane.getScene().getWindow();

            // 3. Changer la scène pour revenir au Login
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Cahier de Texte - Connexion");
            stage.centerOnScreen(); // Pour recentrer la petite fenêtre de login
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}