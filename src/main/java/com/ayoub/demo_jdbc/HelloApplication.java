package com.ayoub.demo_jdbc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(
                getClass().getResource("/com/ayoub/demo_jdbc/Etudiant.fxml")
        );
        primaryStage.setTitle("Gestion Etudiants");
        primaryStage.setScene(new Scene(root, 620, 520));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}