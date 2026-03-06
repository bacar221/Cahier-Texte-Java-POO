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
  
  public boolean deleteSeance(int idSeance) {
	    String sql = "DELETE FROM seances WHERE id = ?";
	    try (Connection conn = Database.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        
	        stmt.setInt(1, idSeance);
	        return stmt.executeUpdate() > 0; // Renvoie true si une ligne a été supprimée
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
  
  public int countValidatedSeances() {
	    String sql = "SELECT COUNT(*) FROM seances WHERE statut = 'VALIDE'";
	    try (Connection conn = Database.getConnection();
	         Statement stmt = conn.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {
	        if (rs.next()) return rs.getInt(1);
	    } catch (SQLException e) { e.printStackTrace(); }
	    return 0;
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