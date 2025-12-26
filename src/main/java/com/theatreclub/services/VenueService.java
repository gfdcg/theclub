package com.theatreclub.services;

import com.theatreclub.dao.VenueDao;
import com.theatreclub.dao.VenueDaoImpl;
import com.theatreclub.models.Venue;

import java.util.List;

public class VenueService {

    private final VenueDao venueDao = new VenueDaoImpl();

    // ➕ AJOUT
    public boolean addVenue(Venue v) {
        if (v.getName() == null || v.getName().trim().isEmpty()) {
            return false;
        }
        if (v.getCapacity() <= 0) {
            return false;
        }

        venueDao.save(v);
        return true;
    }

    // ✏️ MODIFICATION
    public boolean editVenue(Venue v) {
        if (v.getId() <= 0) return false;
        if (v.getName() == null || v.getName().trim().isEmpty()) {
            return false;
        }
        if (v.getCapacity() <= 0) {
            return false;
        }

        venueDao.update(v);
        return true;
    }

    // 🗑️ SUPPRESSION
    public boolean deleteVenue(int id) {
        if (id <= 0) return false;

        venueDao.delete(id);
        return true;
    }

    // 📋 LISTE
    public List<Venue> getAllVenues() {
        return venueDao.findAll();
    }
}
