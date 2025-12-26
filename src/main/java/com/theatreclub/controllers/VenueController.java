package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Venue;
import com.theatreclub.services.VenueService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class VenueController {

    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField capacityField;

    @FXML private TableView<Venue> venueTable;
    @FXML private TableColumn<Venue, Integer> colId;
    @FXML private TableColumn<Venue, String> colName;
    @FXML private TableColumn<Venue, String> colAddress;
    @FXML private TableColumn<Venue, Integer> colCapacity;
    @FXML private Label messageLabel;

    private final VenueService venueService = new VenueService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colCapacity.setCellValueFactory(new PropertyValueFactory<>("capacity"));

        venueTable.getSelectionModel().selectedItemProperty().addListener((obs, oldV, v) -> {
            if (v != null) {
                nameField.setText(v.getName());
                addressField.setText(v.getAddress());
                capacityField.setText(String.valueOf(v.getCapacity()));
            }
        });

        loadTable();
    }

    private void loadTable() {
        venueTable.setItems(FXCollections.observableArrayList(venueService.getAllVenues()));
    }

    @FXML
    private void onAdd() {
        try {
            Venue v = new Venue();
            v.setName(nameField.getText());
            v.setAddress(addressField.getText());
            v.setCapacity(Integer.parseInt(capacityField.getText()));

            boolean ok = venueService.addVenue(v); // <-- doit retourner boolean
            if (ok) {
                messageLabel.setText("✅ Lieu ajouté");
                clearFields();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur lors de l'ajout");
            }
        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }


    @FXML
    private void onUpdate() {
        Venue selected = venueTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("⚠️ Sélectionne un lieu à modifier");
            return;
        }

        try {
            selected.setName(nameField.getText());
            selected.setAddress(addressField.getText());
            selected.setCapacity(Integer.parseInt(capacityField.getText()));

            boolean ok = venueService.editVenue(selected); // <-- boolean
            if (ok) {
                messageLabel.setText("✅ Lieu modifié");
                clearFields();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur lors de la modification");
            }
        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }

    @FXML
    private void onDelete() {
        Venue selected = venueTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("⚠️ Sélectionne un lieu à supprimer");
            return;
        }

        try {
            boolean ok = venueService.deleteVenue(selected.getId()); // <-- boolean
            if (ok) {
                messageLabel.setText("✅ Lieu supprimé");
                clearFields();
                loadTable();
            } else {
                messageLabel.setText("❌ Erreur lors de la suppression");
            }
        } catch (Exception e) {
            messageLabel.setText("❌ " + e.getMessage());
        }
    }



    @FXML
    private void onRefresh() {
        loadTable();
        clearFields();
        messageLabel.setText("🔄 Actualisé");
    }

    private void clearFields() {
        nameField.clear();
        addressField.clear();
        capacityField.clear();
        venueTable.getSelectionModel().clearSelection();
    }

    private void alert(String title, String msg, Alert.AlertType type) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    public void retourHome() {
        SceneManager.showHome();
    }
}
