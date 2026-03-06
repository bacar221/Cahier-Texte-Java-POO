package com.ecole.dao;
import java.util.List;
import java.util.ArrayList;
import com.ecole.models.*;
import com.ecole.utils.Database;
import java.sql.*;

public class UserDAO {
    public Utilisateur login(String email, String password) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND password = ?";
        try (Connection conn = Database.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String role = rs.getString("role");
                int id = rs.getInt("id");
                String n = rs.getString("nom"), p = rs.getString("prenom");
                if (role.equals("CHEF")) return new Chef(id, n, p, email);
                if (role.equals("ENSEIGNANT")) return new Enseignant(id, n, p, email);
                if (role.equals("RESPONSABLE")) return new Responsable(id, n, p, email);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean createUser(String nom, String prenom, String email, String pass, String role) {
    String sql = "INSERT INTO utilisateurs (nom, prenom, email, password, role, est_valide) VALUES (?, ?, ?, ?, ?, 1)";
    try (Connection conn = Database.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, nom);
        stmt.setString(2, prenom);
        stmt.setString(3, email);
        stmt.setString(4, pass);
        stmt.setString(5, role);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
   
    public int countUsers() {
        String sql = "SELECT COUNT(*) FROM utilisateurs";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
    
    public List<Utilisateur> getEnseignants() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role = 'ENSEIGNANT'";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                // On crée des objets Enseignant
                liste.add(new Enseignant(rs.getInt("id"), rs.getString("nom"), 
                                        rs.getString("prenom"), rs.getString("email")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }
}