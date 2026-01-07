package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.utils.DbConnection;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class HomeController implements Initializable {

    @FXML
    private Label memberCount;

    @FXML
    private Label venueCount;

    @FXML
    private Label eventCount;

    @FXML
    private Label reservationCount;

    @FXML
    private VBox memberCard;

    @FXML
    private VBox venueCard;

    @FXML
    private VBox eventCard;

    @FXML
    private VBox reservationCard;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadCounts();
    }

    // Charger les statistiques depuis la base de données
    private void loadCounts() {
        memberCount.setText(getCount("membres"));
        venueCount.setText(getCount("venues"));
        eventCount.setText(getCount("events"));
        reservationCount.setText(getCount("reservations"));
    }

    private String getCount(String tableName) {
        String sql = "SELECT COUNT(*) FROM " + tableName;
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return String.valueOf(rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    @FXML
    private void openMembers() {
        SceneManager.showMembres(); // Membres : membres_view.fxml
    }

    @FXML
    private void openVenues() {
        SceneManager.showVenues(); // Lieux : venues_view.fxml
    }

    @FXML
    private void openEvents() {
        SceneManager.showEvents(); // Événements : events_view.fxml
    }

    @FXML
    private void openReservations() {
        SceneManager.showReservations(); // Réservations : reservations_view.fxml
    }

    @FXML
    private void logout() {
        SceneManager.showLogin(); // Retour vers la page de login
    }

    // Animations des cartes (effet hover)
    @FXML
    private void onCardHover(MouseEvent event) {
        VBox card = (VBox) event.getSource();
        card.setScaleX(1.05);
        card.setScaleY(1.05);
        card.setStyle(card.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10,0,0,0);");
    }

    @FXML
    private void onCardExit(MouseEvent event) {
        VBox card = (VBox) event.getSource();
        card.setScaleX(1);
        card.setScaleY(1);
        card.setStyle(card.getStyle().replaceAll("-fx-effect: dropshadow\\(.*?\\);", ""));
    }
}
