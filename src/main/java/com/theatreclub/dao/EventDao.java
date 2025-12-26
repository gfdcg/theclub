package com.theatreclub.dao;

import com.theatreclub.models.Event;
import java.util.List;

public interface EventDao {
    void save(Event e);
    void update(Event e);
    void delete(int id);
    List<Event> findAll();
}
