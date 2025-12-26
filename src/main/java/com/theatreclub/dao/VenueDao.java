package com.theatreclub.dao;

import com.theatreclub.models.Venue;
import java.util.List;

public interface VenueDao {
    void save(Venue venue);
    void update(Venue venue);
    void delete(int id);
    List<Venue> findAll();
}
