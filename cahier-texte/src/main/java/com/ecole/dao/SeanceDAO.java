package com.ecole.dao;

import com.ecole.models.Seance;
import com.ecole.utils.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeanceDAO {
    public List<Seance> getSeancesByEnseignant(int idEnseignant) {
        List<Seance> liste = new ArrayList<>();
        String sql = "SELECT s.*, c.nom_cours FROM seances s " + "JOIN cours c ON s.id_cours = c.id " + "WHERE c.id_enseignant = ? ORDER BY s.date_seance DESC";
        
        try (Connection conn = Database.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEnseignant);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                liste.add(new Seance(
                    rs.getInt("id"),
                    rs.getString("nom_cours"),
                    rs.getDate("date_seance").toLocalDate(),
                    rs.getInt("duree"),
                    rs.getString("contenu"),
                    rs.getString("statut")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

  public List<Seance> getAllPendingSeances() {
    List<Seance> liste = new ArrayList<>();
    // On récupère les séances avec le nom du cours en faisant une jointure (JOIN)
    String sql = "SELECT s.*, c.nom_cours FROM seances s " +
                "JOIN cours c ON s.id_cours = c.id " +
                "WHERE s.statut = 'EN_ATTENTE'";
    
    try (Connection conn = Database.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
        
        while (rs.next()) {
            liste.add(new Seance(
                rs.getInt("id"),
                rs.getString("nom_cours"),
                rs.getDate("date_seance").toLocalDate(),
                rs.getInt("duree"),
                rs.getString("contenu"),
                rs.getString("statut")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return liste;
}
    public List<Seance> getAllValidatedSeances() {
    List<Seance> liste = new ArrayList<>();
    // On récupère uniquement ce qui a été VALIDÉ par le responsable
    String sql = "SELECT s.*, c.nom_cours FROM seances s " +
                 "JOIN cours c ON s.id_cours = c.id " +
                 "WHERE s.statut = 'VALIDE' ORDER BY s.date_seance ASC";
                 
    try (Connection conn = Database.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        
        while (rs.next()) {
            liste.add(new Seance(
                rs.getInt("id"),
                rs.getString("nom_cours"),
                rs.getDate("date_seance").toLocalDate(),
                rs.getInt("duree"),
                rs.getString("contenu"),
                rs.getString("statut")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return liste;
}

}