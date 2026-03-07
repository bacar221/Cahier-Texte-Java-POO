package com.ecole.dao;

import com.ecole.models.*;
import com.ecole.utils.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // 1. Connexion (On ne laisse passer que les comptes validés)
    public Utilisateur login(String email, String password) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND password = ? AND est_valide = 1";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String role = rs.getString("role");
                boolean valide = rs.getBoolean("est_valide");

                if (role.equals("CHEF")) return new Chef(id, nom, prenom, email, valide);
                if (role.equals("ENSEIGNANT")) return new Enseignant(id, nom, prenom, email, valide);
                if (role.equals("RESPONSABLE")) return new Responsable(id, nom, prenom, email, valide);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // 2. Récupérer tous les utilisateurs (pour le tableau du Chef)
    public List<Utilisateur> getAllUsers() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role != 'CHEF'";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String email = rs.getString("email");
                String role = rs.getString("role");
                boolean valide = rs.getBoolean("est_valide");

                if (role.equals("ENSEIGNANT")) {
                    liste.add(new Enseignant(id, nom, prenom, email, valide));
                } else if (role.equals("RESPONSABLE")) {
                    liste.add(new Responsable(id, nom, prenom, email, valide));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 3. Récupérer uniquement les enseignants (pour le ComboBox d'assignation)
    public List<Utilisateur> getEnseignants() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role = 'ENSEIGNANT'";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Enseignant(rs.getInt("id"), rs.getString("nom"), 
                        rs.getString("prenom"), rs.getString("email"), rs.getBoolean("est_valide")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 4. Créer un utilisateur (Par défaut non validé : 0)
    public boolean createUser(String nom, String prenom, String email, String pass, String role) {
        String sql = "INSERT INTO utilisateurs (nom, prenom, email, password, role, est_valide) VALUES (?, ?, ?, ?, ?, 0)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nom);
            stmt.setString(2, prenom);
            stmt.setString(3, email);
            stmt.setString(4, pass);
            stmt.setString(5, role);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    // 5. Valider un compte (Passer de 0 à 1)
    public boolean validerCompte(int id) {
        String sql = "UPDATE utilisateurs SET est_valide = 1 WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    // 6. Supprimer un utilisateur
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM utilisateurs WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    // 7. Compter les utilisateurs (pour les stats)
    public int countUsers() {
        String sql = "SELECT COUNT(*) FROM utilisateurs";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}