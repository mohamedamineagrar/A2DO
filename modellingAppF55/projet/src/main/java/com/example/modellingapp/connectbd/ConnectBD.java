package com.example.modellingapp.connectbd;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


import java.sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;
/**
 *
 * @author hp
 */
public class ConnectBD {
    public static Connection getConnection() {
        Connection con = null;
        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");


            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "1234");
        } catch(ClassNotFoundException | SQLException e){
            System.out.println("Erreur Connexion:"+e.getMessage());
        
        } 
        return con;
        
    }
    public static void closeConnection(Connection con){
        try{
            if(con != null && !con.isClosed()){
                con.close();
                System.out.println("Connexion fermée");
            }
        }  catch(SQLException e){
            System.out.println("Erreur lors de la fermeture:"+e.getMessage());
        }
    }
    public static void main(String  args[]){
        Connection con=getConnection();
        if(con!=null){
            System.out.println("Connexion réussi!");
            closeConnection(con);
        }else{
            System.out.println("Connexion echouée");
        }
        boolean success = UserRegistration.registerUser("AHLAME", "Souk@ensiasd.ma", "2003");
        if (success) {
            System.out.println("Utilisateur enregistré avec succès !");
        } else {
            System.out.println("Échec de l'enregistrement de l'utilisateur.");
        }

        boolean successs=UserLogin.loginUser("oum@ensiasd.ma","1975");
        
        if(successs){
            System.out.println("L utilisateur est connecté !");
            
        }else{
            System.out.println("La conexion est echouée");
        }
    boolean ajout = Historique.ajouterFichierHistorique(1, "model3D_export.obj", "export", "/chemin/vers/model3D_export.obj");
    if (ajout) {
        System.out.println("Fichier exporté ajouté à l'historique !");
    } else {
        System.out.println("Échec de l'ajout dans l'historique.");
    }


    boolean res = Historique.ajouterFichierHistorique(1, "test.obj", "export", "C:/fichiers/test.obj");
    if (res) {
        System.out.println("Ajout réussi !");
    } else {
        System.out.println("Échec de l'ajout dans l'historique.");
    }

    System.out.println("Fichiers exportés pour user 1 :");
    List<FichierHistorique> fichiers = Historique.getHistoriqueParUtilisateur(1);
    for (FichierHistorique f : fichiers) {
        System.out.println("-> " + f.filename + " | " + f.actionDate + " | " + f.filepath);
    }
    }
    
}
           