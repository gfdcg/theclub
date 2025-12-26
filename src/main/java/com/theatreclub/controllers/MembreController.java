package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Membre;
import com.theatreclub.services.MembreService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MembreController {

    @FXML private TextField nomField, roleField, telephoneField, emailField;
    @FXML private Label messageLabel;

    @FXML private TableView<Membre> tableMembres;
    @FXML private TableColumn<Membre, String> nomCol;
    @FXML private TableColumn<Membre, String> roleCol;
    @FXML private TableColumn<Membre, String> telCol;
    @FXML private TableColumn<Membre, String> emailCol;

    private final MembreService membreService = new MembreService();

    @FXML
    public void initialize() {
        // columns
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nom"));
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));
        telCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        // click row => remplir champs
        tableMembres.getSelectionModel().selectedItemProperty().addListener((obs, oldV, m) -> {
            if (m != null) {
                nomField.setText(m.getNom());
                roleField.setText(m.getRole());
                telephoneField.setText(m.getTelephone());
                emailField.setText(m.getEmail());
                messageLabel.setText("");
            }
        });

        loadTable();
    }

    private void loadTable() {
        tableMembres.setItems(FXCollections.observableArrayList(membreService.getAllMembres()));
    }

    private void viderChamps() {
        nomField.clear();
        roleField.clear();
        telephoneField.clear();
        emailField.clear();
        tableMembres.getSelectionModel().clearSelection();
    }

    // ✅ AJOUT
    @FXML
    public void onAjouterMembre() {
        try {
            Membre membre = new Membre(
                    nomField.getText(),
                    roleField.getText(),
                    telephoneField.getText(),
                    emailField.getText()
            );

            if (membreService.ajouterMembre(membre)) {
                messageLabel.setText("✅ Membre ajouté");
                viderChamps();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur");
            }

        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }

    // ✅ MODIFIER (il faut sélectionner une ligne)
    @FXML
    public void onModifierMembre() {
        try {
            Membre selected = tableMembres.getSelectionModel().getSelectedItem();
            if (selected == null) {
                messageLabel.setText("⚠️ Sélectionne un membre à modifier");
                return;
            }

            selected.setNom(nomField.getText());
            selected.setRole(roleField.getText());
            selected.setTelephone(telephoneField.getText());
            selected.setEmail(emailField.getText());

            if (membreService.modifierMembre(selected)) {
                messageLabel.setText("✅ Membre modifié");
                viderChamps();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur");
            }

        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }

    // ✅ SUPPRIMER
    @FXML
    public void onSupprimerMembre() {
        try {
            Membre selected = tableMembres.getSelectionModel().getSelectedItem();
            if (selected == null) {
                messageLabel.setText("⚠️ Sélectionne un membre à supprimer");
                return;
            }

            if (membreService.supprimerMembre(selected.getId())) {
                messageLabel.setText("✅ Membre supprimé");
                viderChamps();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur");
            }

        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }

    // ✅ ACTUALISER
    @FXML
    public void onRefresh() {
        loadTable();
        viderChamps();
        messageLabel.setText("🔄 Actualisé");
    }

    @FXML
    public void retourHome() {
        SceneManager.showHome();
    }
}