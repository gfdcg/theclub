package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Membre;
import com.theatreclub.services.MembreService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MembreController {

    @FXML private TextField nomField, roleField, telephoneField, emailField;
    @FXML private Label messageLabel;

    private final MembreService membreService = new MembreService();

    @FXML
    public void onAjouterMembre() {
        Membre membre = new Membre(
                nomField.getText(),
                roleField.getText(),
                telephoneField.getText(),
                emailField.getText()
        );

        if (membreService.ajouterMembre(membre)) {
            messageLabel.setText("✅ Membre ajouté");
            viderChamps();
        } else {
            messageLabel.setText("❌ Erreur");
        }
    }

    @FXML
    public void retourHome() {
        SceneManager.showHome();
    }

    private void viderChamps() {
        nomField.clear();
        roleField.clear();
        telephoneField.clear();
        emailField.clear();
    }
}
