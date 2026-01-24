/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modellingapp.connectbd;

import java.sql.*;

/**
 *
 * @author hp
 */
public class UserRegistration {
      public static boolean registerUser(String username,String email,String password){
          Connection con=null;
          PreparedStatement pstmt=null;
          boolean registrationSuccess=false;
          
          try{
              
              con=ConnectBD.getConnection();
              String sql = "INSERT INTO users (USERNAME, EMAIL, PASSWORD, CREATED_AT) VALUES (?, ?, ?, ?)";

              pstmt = con.prepareStatement(sql);

              
              pstmt.setString(1, username);
              pstmt.setString(2, email);
              pstmt.setString(3, password);
              pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
              
              int rowsAffected=pstmt.executeUpdate();
              registrationSuccess=rowsAffected>0;
              
              
          }
          catch(SQLException e){
              System.out.println("Erreur SQL:"+e.getMessage());
          }
          finally{
              ConnectBD.closeConnection(con);
          }
          return registrationSuccess;
      }
}
