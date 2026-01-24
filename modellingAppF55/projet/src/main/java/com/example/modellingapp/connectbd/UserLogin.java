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
public class UserLogin {
    
   public static boolean loginUser(String username,String password){
       Connection con=null;
       PreparedStatement pstmt=null;
       ResultSet result=null;
       boolean loginSuccess=false;
      
       try{
           con=ConnectBD.getConnection();
           String sql="SELECT * FROM users where (username=? or email=?) and password=?";
            pstmt=con.prepareStatement(sql);
            
            
            pstmt.setString(1, username);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            
            
            result=pstmt.executeQuery();
            
            if(result.next()){
                loginSuccess=true;
                System.out.println("Connexion réussie !");
            }
            else{
                System.out.println("Nom d'utilisateur ou mot de passe incorrect");
                
            }
            
       }
       catch(SQLException e){
           
           System.out.println("Erreur SQL:"+e.getMessage());
       }
       
       finally{
           ConnectBD.closeConnection(con);
       }


        return loginSuccess;

       
   
}


}
    

