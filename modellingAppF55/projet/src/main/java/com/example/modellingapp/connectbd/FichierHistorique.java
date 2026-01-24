/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modellingapp.connectbd;

import java.sql.Timestamp;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hp
 */
public class FichierHistorique{
        public int id;
        public String filename;
        public String actionType;
        public Timestamp actionDate;
        public String filepath;
        
        public FichierHistorique(int id,String filename,String actionType,Timestamp actionDate,String filepath){
            this.id=id;
            this.filename=filename;
            this.actionType=actionType;
            this.actionDate=actionDate;
            this.filepath=filepath;
        }
    }