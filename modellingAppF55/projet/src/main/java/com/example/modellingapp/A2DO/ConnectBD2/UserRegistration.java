package com.example.modellingapp.A2DO.ConnectBD2;

import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class UserRegistration {

    // Méthode pour enregistrer un utilisateur
    public static boolean registerUser(String username, String email, String password) {
        Connection con = null;
        PreparedStatement pstmt = null;
        boolean registrationSuccess = false;

        try {
            // Connexion à la base de données MySQL
            con = ConnectBD.getConnection(); // Utilisation de la méthode de connexion MySQL

            // Hachage du mot de passe avant de l'enregistrer
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // Requête SQL pour insérer un nouvel utilisateur
            String sql = "INSERT INTO users (USERNAME, EMAIL, PASSWORD, CREATED_AT) VALUES (?, ?, ?, ?)";

            pstmt = con.prepareStatement(sql);

            // Remplir les paramètres de la requête
            pstmt.setString(1, username); // Nom d'utilisateur
            pstmt.setString(2, email); // Email
            pstmt.setString(3, hashedPassword); // Mot de passe haché
            pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis())); // Date de création

            // Exécution de la requête
            int rowsAffected = pstmt.executeUpdate();

            // Vérifier si l'enregistrement a réussi
            registrationSuccess = rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Erreur SQL: " + e.getMessage());
        } finally {
            ConnectBD.closeConnection(con); // Fermer la connexion à la base de données
        }

        return registrationSuccess; // Retourne true si l'enregistrement a réussi, sinon false
    }

    // Méthode pour vérifier un utilisateur avec un mot de passe
    public static boolean verifyUser(String email, String password) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        boolean isValidUser = false;

        try {
            // Connexion à la base de données
            con = ConnectBD.getConnection();

            // Requête pour récupérer les informations de l'utilisateur par email
            String sql = "SELECT PASSWORD FROM users WHERE EMAIL = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, email);

            // Exécution de la requête
            rs = pstmt.executeQuery();

            // Vérifier si l'utilisateur existe
            if (rs.next()) {
                String storedPassword = rs.getString("PASSWORD");

                // Vérifier si le mot de passe fourni correspond au mot de passe haché dans la
                // base
                if (BCrypt.checkpw(password, storedPassword)) {
                    isValidUser = true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur SQL: " + e.getMessage());
        } finally {
            ConnectBD.closeConnection(con);
        }

        return isValidUser; // Retourne true si les informations d'identification sont valides
    }
}
