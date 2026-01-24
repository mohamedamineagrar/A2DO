package com.example.modellingapp.A2DO.ConnectBD2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectBD {

    // Method to obtain a connection to the MySQL database
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load the MySQL JDBC driver
            // Class.forName("com.mysql.cj.jdbc.Driver");

            // URL of the MySQL database
            // String url = "jdbc:mysql://localhost:3306/A2DO"; // Replace "A2DO" with the
            // name of your database
            String url = "jdbc:mysql://host.docker.internal:3307/A2DO";
            String user = "root"; // Replace with your MySQL username
            // String password = ""; // Replace with your MySQL password
            String password = "root";

            // Establish the connection
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection to the database successful!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // Method to close the connection
    public static void closeConnection(Connection con) {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Méthode main pour tester l'ajout d'un utilisateur et la vérification
    public static void main(String[] args) {
        // Test d'ajout d'un utilisateur
        String username = "nouvelUtilisateur";
        String email = "utilisateur@example.com";
        String password = "motdepasse123";

        // Appel de la méthode pour enregistrer l'utilisateur depuis UserRegistration
        boolean success = UserRegistration.registerUser(username, email, password);

        // Affichage du résultat dans la console
        if (success) {
            System.out.println("Utilisateur ajouté avec succès !");
        } else {
            System.out.println("L'ajout de l'utilisateur a échoué.");
        }

        // Vérification si l'utilisateur a bien été ajouté depuis UserLogin
        if (UserLogin.loginUser(email, password)) {
            System.out.println("L'utilisateur est correctement ajouté dans la base de données.");
        } else {
            System.out.println("L'utilisateur n'a pas été trouvé dans la base de données.");
        }
    }
}