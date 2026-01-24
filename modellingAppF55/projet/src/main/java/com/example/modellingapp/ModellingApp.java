package com.example.modellingapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ModellingApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ModellingApp.class.getResource("/com/example/modellingapp/style1.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);
        stage.setTitle("A2DO App");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
        scene.getStylesheets().add(getClass().getResource("/com/example/modellingapp/styleApp.css").toExternalForm());
    }

    public static void main(String[] args) {
        launch();
    }
}