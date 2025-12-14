package com.theatreclub;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {

    private static Stage primaryStage;

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    private static void load(String fxml, String title, int w, int h) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SceneManager.class.getResource("/fxml/" + fxml)
            );
            primaryStage.setScene(new Scene(loader.load(), w, h));
            primaryStage.setTitle(title);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void showLogin() {
        load("login.fxml", "Login", 400, 300);
    }

    public static void showHome() {
        load("home.fxml", "Accueil", 800, 600);
    }
}
