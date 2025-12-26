package com.theatreclub.models;

import java.time.LocalDateTime;

public class Reservation {
    private int id;
    private int eventId;
    private String eventTitle;     // pour affichage
    private int membreId;
    private String membreNom;      // pour affichage
    private int nbPlaces;
    private LocalDateTime reservedAt;
    private String status;

    public Reservation() {}

    public Reservation(int id, int eventId, String eventTitle, int membreId, String membreNom,
                       int nbPlaces, LocalDateTime reservedAt, String status) {
        this.id = id;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.membreId = membreId;
        this.membreNom = membreNom;
        this.nbPlaces = nbPlaces;
        this.reservedAt = reservedAt;
        this.status = status;
    }

    // getters/setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public String getEventTitle() { return eventTitle; }
    public void setEventTitle(String eventTitle) { this.eventTitle = eventTitle; }

    public int getMembreId() { return membreId; }
    public void setMembreId(int membreId) { this.membreId = membreId; }

    public String getMembreNom() { return membreNom; }
    public void setMembreNom(String membreNom) { this.membreNom = membreNom; }

    public int getNbPlaces() { return nbPlaces; }
    public void setNbPlaces(int nbPlaces) { this.nbPlaces = nbPlaces; }

    public LocalDateTime getReservedAt() { return reservedAt; }
    public void setReservedAt(LocalDateTime reservedAt) { this.reservedAt = reservedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
