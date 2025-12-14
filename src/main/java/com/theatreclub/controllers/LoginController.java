package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.services.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private AuthService service = new AuthService();

    @FXML
    private void onLogin() {
        if (service.login(usernameField.getText(), passwordField.getText())) {
            SceneManager.showHome();
        } else {
            errorLabel.setText("Login incorrect");
        }
    }
}
