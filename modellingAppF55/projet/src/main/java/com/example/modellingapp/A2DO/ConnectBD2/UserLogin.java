package com.example.modellingapp.A2DO.ConnectBD2;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class UserLogin {

    // Method to log in a user
    public static boolean loginUser(String username, String password) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet result = null;
        boolean loginSuccess = false;

        try {
            // Connecting to the MySQL database
            con = ConnectBD.getConnection();

            // SQL query to retrieve the user based on the username or email
            String sql = "SELECT * FROM users WHERE (username=? OR email=?)";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, username);  // Search by username
            pstmt.setString(2, username);  // or by email

            result = pstmt.executeQuery();

            if (result.next()) {
                // Retrieve the hashed password from the database
                String storedPassword = result.getString("PASSWORD");

                // Check if the provided password matches the hashed password
                if (BCrypt.checkpw(password, storedPassword)) {
                    loginSuccess = true;
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Incorrect username or password");
                }
            } else {
                System.out.println("Incorrect username or password");
            }

        } catch (SQLException e) {
            System.out.println("SQL error: " + e.getMessage());
        } finally {
            ConnectBD.closeConnection(con);  // Close the database connection
        }

        return loginSuccess;  // Returns true if login is successful, otherwise false
    }
}


