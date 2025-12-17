package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Membre;
import com.theatreclub.services.MembreService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ListeMembresController {

    @FXML private TableView<Membre> tableMembres;
    @FXML private TableColumn<Membre, String> nomCol, roleCol, telCol, emailCol;

    private final MembreService membreService = new MembreService();

    @FXML
    public void initialize() {
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nom"));
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));
        telCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        tableMembres.setItems(
                FXCollections.observableArrayList(membreService.getAllMembres())
        );
    }

    @FXML
    public void retourHome() {
        SceneManager.showHome();
    }
}
