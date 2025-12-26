package com.theatreclub.dao;

import com.theatreclub.models.Reservation;
import java.util.List;

public interface ReservationDao {
    void save(Reservation r);
    void update(Reservation r);
    void delete(int id);
    List<Reservation> findAll();

    int totalReservedPlacesForEvent(int eventId);
}
