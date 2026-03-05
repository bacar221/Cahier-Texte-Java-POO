package com.ecole.utils;
import java.sql.*;

public class Database {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/gestion_cahier_texte";
        return DriverManager.getConnection(url, "root", "");
    }
}