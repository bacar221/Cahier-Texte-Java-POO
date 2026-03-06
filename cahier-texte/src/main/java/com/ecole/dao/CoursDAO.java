package com.ecole.dao;

import com.ecole.models.Cours;
import com.ecole.utils.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
}