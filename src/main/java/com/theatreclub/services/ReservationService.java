package com.theatreclub.services;

import com.theatreclub.dao.ReservationDao;
import com.theatreclub.dao.ReservationDaoImpl;
import com.theatreclub.models.Reservation;

import java.util.List;

public class ReservationService {

    private final ReservationDao reservationDao = new ReservationDaoImpl();

    // ➕ Ajouter une réservation
    public void addReservation(Reservation r) {
        validate(r);
        reservationDao.save(r);
    }

    // ✏️ Modifier une réservation
    public void editReservation(Reservation r) {
        if (r.getId() <= 0) {
            throw new IllegalArgumentException("ID de réservation invalide");
        }
        validate(r);
        reservationDao.update(r);
    }

    // ❌ Supprimer une réservation
    public void deleteReservation(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        reservationDao.delete(id);
    }

    // 📋 Liste des réservations
    public List<Reservation> getAll() {
        return reservationDao.findAll();
    }

    // 🔒 Validation commune
    private void validate(Reservation r) {
        if (r.getEventId() <= 0) {
            throw new IllegalArgumentException("Événement invalide");
        }
        if (r.getMembreId() <= 0) {
            throw new IllegalArgumentException("Membre invalide");
        }
        if (r.getNbPlaces() <= 0) {
            throw new IllegalArgumentException("Nombre de places invalide");
        }
        if (r.getStatus() == null || r.getStatus().isEmpty()) {
            throw new IllegalArgumentException("Statut obligatoire");
        }
    }
}
