package com.example.modellingapp.A2DO.src.controllers;

import com.example.modellingapp.A2DO.src.views.Shape3DSelector;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class Shape3DSelectorController implements Initializable {
    @FXML private VBox root;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Shape3DSelector selector = new Shape3DSelector();
        VBox ui = selector.createSelectorContainer();
        root.getChildren().setAll(ui.getChildren());
    }
}