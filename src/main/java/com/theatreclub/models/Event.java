package com.theatreclub.models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private int id;
    private String title;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private int venueId;

    // (optionnel) juste pour l'affichage (nom du lieu)
    private String venueName;

    private double price;

    public Event() {}

    public Event(int id, String title, LocalDate eventDate, LocalTime eventTime, int venueId, String venueName, double price) {
        this.id = id;
        this.title = title;
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.venueId = venueId;
        this.venueName = venueName;
        this.price = price;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }

    public LocalTime getEventTime() { return eventTime; }
    public void setEventTime(LocalTime eventTime) { this.eventTime = eventTime; }

    public int getVenueId() { return venueId; }
    public void setVenueId(int venueId) { this.venueId = venueId; }

    public String getVenueName() { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
