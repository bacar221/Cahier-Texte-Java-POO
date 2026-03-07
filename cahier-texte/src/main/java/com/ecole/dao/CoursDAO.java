package com.ecole.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ecole.models.Cours;
import com.ecole.utils.Database;

public class CoursDAO {
   public List<Cours> getCoursByEnseignant(int idEnseignant) {
    List<Cours> liste = new ArrayList<>();
    String sql = "SELECT * FROM cours WHERE id_enseignant = ?";
    try (Connection conn = Database.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, idEnseignant);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            System.out.println("Cours trouvé : " + rs.getString("nom_cours")); // <--- AJOUTE CETTE LIGNE
            liste.add(new Cours(rs.getInt("id"), rs.getString("nom_cours")));
        }
        
    } catch (SQLException e) { e.printStackTrace(); }
    
    System.out.println("Nombre de cours envoyés à l'interface : " + liste.size()); // <--- ET CELLE-CI
    return liste;
}
   
// Récupérer tous les cours assignés pour le Chef
public List<Cours> getAllCoursWithProfs() {
    List<Cours> liste = new ArrayList<>();
    String sql = "SELECT c.id, c.nom_cours, u.nom, u.prenom FROM cours c " +
                 "JOIN utilisateurs u ON c.id_enseignant = u.id";
    try (Connection conn = Database.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        while (rs.next()) {
            String prof = rs.getString("prenom") + " " + rs.getString("nom");
            liste.add(new Cours(rs.getInt("id"), rs.getString("nom_cours"), prof));
        }
    } catch (SQLException e) { e.printStackTrace(); }
    return liste;
}

   
   public boolean createCours(String nom, int idEnseignant) {
	    String sql = "INSERT INTO cours (nom_cours, id_enseignant) VALUES (?, ?)";
	    try (Connection conn = com.ecole.utils.Database.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        stmt.setString(1, nom);
	        stmt.setInt(2, idEnseignant);
	        return stmt.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
   
// Supprimer un cours (si le chef s'est trompé)
   public boolean deleteCours(int id) {
    String sql = "DELETE FROM cours WHERE id = ?";
    try (Connection conn = Database.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) { return false; }
}
}