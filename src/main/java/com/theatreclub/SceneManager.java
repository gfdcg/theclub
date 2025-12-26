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


    public static void showMembres() {
        loadScene("membres_view.fxml");
    }
    public static void showVenues() {
        loadScene("venues_view.fxml");
    }
    public static void showEvents() {
        loadScene("events_view.fxml");
    }
    public static void showReservations() {
        loadScene("reservations_view.fxml");
    }

    private static void loadScene(String fxml) {
        try {
            var url = SceneManager.class.getResource("/fxml/" + fxml);
            if (url == null) {
                throw new RuntimeException("FXML introuvable : " + fxml);
            }
            Parent root = FXMLLoader.load(url);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
