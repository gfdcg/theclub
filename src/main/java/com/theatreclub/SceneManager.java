package com.theatreclub;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage stage;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void showLogin() {
        loadScene("login.fxml");
    }

    public static void showHome() {
        loadScene("home.fxml");
    }

    public static void showAjouterMembre() {
        loadScene("ajouter_membre.fxml");
    }

    public static void showListeMembres() {
        loadScene("liste_membres.fxml");  // ⚠️ PAS ajouter_membre.fxml
    }


    private static void loadScene(String fxml) {
        try {
            Parent root = FXMLLoader.load(
                    SceneManager.class.getResource("/fxml/" + fxml)
            );
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
