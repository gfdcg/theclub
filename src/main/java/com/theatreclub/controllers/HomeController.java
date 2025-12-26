package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import javafx.fxml.FXML;

public class HomeController {


    @FXML
    private void openEvents() {
        SceneManager.showEvents();
    }
    @FXML
    private void openMembers() {
        SceneManager.showMembres(); // page gestion membres (membres_view.fxml)
    }

    @FXML
    private void openVenues() {
        SceneManager.showVenues();
    }
    @FXML
    private void openReservations() {
        SceneManager.showReservations();
    }


    @FXML
    public void logout() {
        SceneManager.showLogin();
    }
}
