package com.theatreclub.controllers;

import com.theatreclub.SceneManager;
import com.theatreclub.models.Event;
import com.theatreclub.models.Venue;
import com.theatreclub.services.EventService;
import com.theatreclub.services.VenueService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class EventController {

    @FXML private TextField titleField;
    @FXML private DatePicker datePicker;
    @FXML private TextField timeField;
    @FXML private ComboBox<Venue> venueCombo;
    @FXML private TextField priceField;

    @FXML private Label messageLabel;

    @FXML private TableView<Event> eventTable;
    @FXML private TableColumn<Event, Integer> colId;
    @FXML private TableColumn<Event, String> colTitle;
    @FXML private TableColumn<Event, Object> colDate;   // LocalDate
    @FXML private TableColumn<Event, Object> colTime;   // LocalTime
    @FXML private TableColumn<Event, String> colVenue;  // venueName
    @FXML private TableColumn<Event, Double> colPrice;

    private final EventService eventService = new EventService();
    private final VenueService venueService = new VenueService();

    private final DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    public void initialize() {
        // table
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("eventDate"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("eventTime"));
        colVenue.setCellValueFactory(new PropertyValueFactory<>("venueName"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        // combo venues
        venueCombo.setItems(FXCollections.observableArrayList(venueService.getAllVenues()));
        venueCombo.setCellFactory(list -> new ListCell<>() {
            @Override protected void updateItem(Venue v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? "" : v.getName());
            }
        });
        venueCombo.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Venue v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? "" : v.getName());
            }
        });

        // click row -> remplir champs
        eventTable.getSelectionModel().selectedItemProperty().addListener((obs, old, e) -> {
            if (e != null) {
                titleField.setText(e.getTitle());
                datePicker.setValue(e.getEventDate());
                timeField.setText(e.getEventTime().format(timeFmt));
                priceField.setText(String.valueOf(e.getPrice()));

                // sélectionner le bon venue dans combo
                venueCombo.getItems().stream()
                        .filter(v -> v.getId() == e.getVenueId())
                        .findFirst()
                        .ifPresent(v -> venueCombo.getSelectionModel().select(v));
            }
        });

        loadTable();
    }

    private void loadTable() {
        eventTable.setItems(FXCollections.observableArrayList(eventService.getAllEvents()));
    }

    @FXML
    private void onAdd() {
        try {
            Event e = buildFromFields(false);
            if (eventService.ajouterEvent(e)) {
                messageLabel.setText("✅ Événement ajouté");
                clearFields();
                loadTable();
            }
        } catch (Exception ex) {
            messageLabel.setText("❌ " + ex.getMessage());
        }
    }

    @FXML
    private void onUpdate() {
        try {
            Event selected = eventTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                messageLabel.setText("⚠️ Sélectionne un événement à modifier");
                return;
            }
            Event e = buildFromFields(true);
            e.setId(selected.getId());

            if (eventService.modifierEvent(e)) {
                messageLabel.setText("✅ Événement modifié");
                clearFields();
                loadTable();
            }
        } catch (Exception ex) {
            messageLabel.setText("❌ " + ex.getMessage());
        }
    }

    @FXML
    private void onDelete() {
        try {
            Event selected = eventTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                messageLabel.setText("⚠️ Sélectionne un événement à supprimer");
                return;
            }
            if (eventService.supprimerEvent(selected.getId())) {
                messageLabel.setText("✅ Événement supprimé");
                clearFields();
                loadTable();
            }
        } catch (Exception ex) {
            messageLabel.setText("❌ " + ex.getMessage());
        }
    }

    @FXML
    private void onRefresh() {
        loadTable();
        clearFields();
        messageLabel.setText("✅ Actualisé");
    }

    private Event buildFromFields(boolean needId) {
        Event e = new Event();
        e.setTitle(titleField.getText());

        if (datePicker.getValue() == null) {
            throw new IllegalArgumentException("Date obligatoire");
        }
        e.setEventDate(datePicker.getValue());

        if (timeField.getText() == null || timeField.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Heure obligatoire (ex: 20:30)");
        }
        e.setEventTime(LocalTime.parse(timeField.getText().trim(), timeFmt));

        Venue v = venueCombo.getSelectionModel().getSelectedItem();
        if (v == null) throw new IllegalArgumentException("Lieu obligatoire");
        e.setVenueId(v.getId());

        double price = 0;
        if (priceField.getText() != null && !priceField.getText().trim().isEmpty()) {
            price = Double.parseDouble(priceField.getText().trim());
        }
        e.setPrice(price);

        return e;
    }

    private void clearFields() {
        titleField.clear();
        datePicker.setValue(null);
        timeField.clear();
        priceField.clear();
        venueCombo.getSelectionModel().clearSelection();
        eventTable.getSelectionModel().clearSelection();
    }

    @FXML
    public void retourHome() {
        SceneManager.showHome();
    }
}
