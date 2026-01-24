/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modellingapp.connectbd;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author hp
 */

public class Historique{
    
    public static boolean ajouterFichierHistorique(int userId, String filename, String actionType, String filepath){
        
        Connection con=null;
        PreparedStatement pstmt=null;
        boolean success=false;
        
        try{
            con= ConnectBD.getConnection();
            String sql="INSERT INTO fileHistory(user_id,filename,action_type,action_date,filepath) VALUES (?,?,?,CURRENT_TIMESTAMP,?)";
                    
            pstmt=con.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.setString(2, filename);
            pstmt.setString(3, actionType);
            pstmt.setString(4,filepath);
            
            int rows=pstmt.executeUpdate();
            success=rows>0;
            
        }
        catch(SQLException e){
            System.out.println("Erreur SQL (ajout historique):"+e.getMessage());
        }
        finally{
            ConnectBD.closeConnection(con);
        }
        return success;
    }
    
    public static List<FichierHistorique> getHistoriqueParUtilisateur(int userId){
        List<FichierHistorique> fichiers=new ArrayList<>();
        Connection con=null;
        PreparedStatement pstmt=null;
        ResultSet rs=null;
        
        try{
            con=ConnectBD.getConnection();
            String sql="SELECT * FROM fileHistory WHERE user_id=? AND action_type='export' ORDER BY action_date DESC";
            pstmt=con.prepareStatement(sql);
            pstmt.setInt(1,userId);
            rs=pstmt.executeQuery();
            
            while(rs.next()){
                fichiers.add(new FichierHistorique(rs.getInt("id"),rs.getString("filename"),rs.getString("action_type"),rs.getTimestamp("action_date"),rs.getString("filepath")));
                
            }
        }   
            catch(SQLException e){
                    System.out.println("Erreur SQL (lecture historique):"+e.getMessage());
            }
            
            finally{
                    ConnectBD.closeConnection(con);
            }
            
            return fichiers;
        }
    }

    

