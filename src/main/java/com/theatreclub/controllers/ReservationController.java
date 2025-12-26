package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Event;
import com.theatreclub.models.Membre;
import com.theatreclub.models.Reservation;
import com.theatreclub.services.EventService;
import com.theatreclub.services.MembreService;
import com.theatreclub.services.ReservationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.format.DateTimeFormatter;

public class ReservationController {

    @FXML private ComboBox<Event> eventCombo;
    @FXML private ComboBox<Membre> membreCombo;
    @FXML private TextField nbPlacesField;
    @FXML private ComboBox<String> statusCombo;

    @FXML private TableView<Reservation> reservationTable;
    @FXML private TableColumn<Reservation, Integer> colId;
    @FXML private TableColumn<Reservation, String> colEvent;
    @FXML private TableColumn<Reservation, String> colMembre;
    @FXML private TableColumn<Reservation, Integer> colNb;
    @FXML private TableColumn<Reservation, String> colStatus;
    @FXML private TableColumn<Reservation, String> colAt;

    private final ReservationService reservationService = new ReservationService();
    private final EventService eventService = new EventService();
    private final MembreService membreService = new MembreService();

    @FXML
    public void initialize() {
        // table columns
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colEvent.setCellValueFactory(new PropertyValueFactory<>("eventTitle"));
        colMembre.setCellValueFactory(new PropertyValueFactory<>("membreNom"));
        colNb.setCellValueFactory(new PropertyValueFactory<>("nbPlaces"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAt.setCellValueFactory(cell -> {
            var dt = cell.getValue().getReservedAt();
            String s = (dt == null) ? "" : dt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            return new javafx.beans.property.SimpleStringProperty(s);
        });

        // combos
        eventCombo.setItems(FXCollections.observableArrayList(eventService.getAllEvents()));
        membreCombo.setItems(FXCollections.observableArrayList(membreService.getAllMembres()));
        statusCombo.setItems(FXCollections.observableArrayList("CONFIRMED", "CANCELLED"));
        statusCombo.getSelectionModel().select("CONFIRMED");

        // affichage lisible dans ComboBox
        eventCombo.setCellFactory(cb -> new ListCell<>() {
            @Override protected void updateItem(Event item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getTitle());
            }
        });
        eventCombo.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Event item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getTitle());
            }
        });

        membreCombo.setCellFactory(cb -> new ListCell<>() {
            @Override protected void updateItem(Membre item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNom());
            }
        });
        membreCombo.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Membre item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNom());
            }
        });

        // click row -> remplir champs
        reservationTable.getSelectionModel().selectedItemProperty().addListener((obs, oldV, r) -> {
            if (r != null) {
                nbPlacesField.setText(String.valueOf(r.getNbPlaces()));
                statusCombo.getSelectionModel().select(r.getStatus());
                // sélectionner Event & Membre via id
                eventCombo.getItems().stream().filter(e -> e.getId() == r.getEventId()).findFirst().ifPresent(eventCombo::setValue);
                membreCombo.getItems().stream().filter(m -> m.getId() == r.getMembreId()).findFirst().ifPresent(membreCombo::setValue);
            }
        });

        loadTable();
    }

    private void loadTable() {
        reservationTable.setItems(FXCollections.observableArrayList(reservationService.getAll()));
    }

    @FXML
    private void onAdd() {
        try {
            Event ev = eventCombo.getValue();
            Membre mb = membreCombo.getValue();
            if (ev == null || mb == null) throw new IllegalArgumentException("Choisis un événement et un membre.");

            Reservation r = new Reservation();
            r.setEventId(ev.getId());
            r.setMembreId(mb.getId());
            r.setNbPlaces(Integer.parseInt(nbPlacesField.getText()));
            r.setStatus(statusCombo.getValue());

            reservationService.addReservation(r);

            clearFields();
            loadTable();
            alert("Succès", "✅ Réservation ajoutée !");
        } catch (Exception e) {
            alert("Erreur", "❌ " + e.getMessage());
        }
    }

    @FXML
    private void onUpdate() {
        Reservation selected = reservationTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Info", "Sélectionne une réservation."); return; }

        try {
            Event ev = eventCombo.getValue();
            Membre mb = membreCombo.getValue();
            if (ev == null || mb == null) throw new IllegalArgumentException("Choisis un événement et un membre.");

            selected.setEventId(ev.getId());
            selected.setMembreId(mb.getId());
            selected.setNbPlaces(Integer.parseInt(nbPlacesField.getText()));
            selected.setStatus(statusCombo.getValue());

            reservationService.editReservation(selected);

            clearFields();
            loadTable();
            alert("Succès", "✅ Réservation modifiée !");
        } catch (Exception e) {
            alert("Erreur", "❌ " + e.getMessage());
        }
    }

    @FXML
    private void onDelete() {
        Reservation selected = reservationTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Info", "Sélectionne une réservation."); return; }

        try {
            reservationService.deleteReservation(selected.getId());
            clearFields();
            loadTable();
            alert("Succès", "✅ Réservation supprimée !");
        } catch (Exception e) {
            alert("Erreur", "❌ " + e.getMessage());
        }
    }

    @FXML
    private void onRefresh() {
        loadTable();
        clearFields();
    }

    private void clearFields() {
        nbPlacesField.clear();
        eventCombo.getSelectionModel().clearSelection();
        membreCombo.getSelectionModel().clearSelection();
        statusCombo.getSelectionModel().select("CONFIRMED");
        reservationTable.getSelectionModel().clearSelection();
    }

    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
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
