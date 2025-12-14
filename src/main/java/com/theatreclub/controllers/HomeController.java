package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import javafx.fxml.FXML;

public class HomeController {

    @FXML
    private void logout() {
        SceneManager.showLogin();
    }
}
