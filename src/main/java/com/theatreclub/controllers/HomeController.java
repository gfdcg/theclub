package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import javafx.fxml.FXML;

public class HomeController {

    @FXML
    public void showMembres() {
        System.out.println("CLICK MEMBERS");
        SceneManager.showListeMembres();   // ✅ LISTE
    }

    @FXML
    public void goToAjouterMembre() {
        SceneManager.showAjouterMembre();  // ✅ AJOUT
    }

    @FXML
    public void logout() {
        SceneManager.showLogin();
    }
}
