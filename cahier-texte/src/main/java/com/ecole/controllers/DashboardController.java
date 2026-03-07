package com.ecole.controllers;

import com.ecole.dao.UserDAO;
import com.ecole.dao.SeanceDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML private Label lblUsers, lblSeancesValides, lblSeancesAttente;

    private UserDAO userDao = new UserDAO();
    private SeanceDAO seanceDAO = new SeanceDAO();

    public void initData() {
        // On récupère les comptes réels depuis la base de données
        lblUsers.setText(String.valueOf(userDao.countUsers()));
        lblSeancesValides.setText(String.valueOf(seanceDAO.countValidatedSeances()));
        
        // On va ajouter une petite méthode countPendingSeances dans SeanceDAO
        lblSeancesAttente.setText(String.valueOf(seanceDAO.countPendingSeances()));
    }
}