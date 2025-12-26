package com.theatreclub.services;

import com.theatreclub.dao.EventDao;
import com.theatreclub.dao.EventDaoImpl;
import com.theatreclub.models.Event;

import java.util.List;

public class EventService {

    private final EventDao eventDao = new EventDaoImpl();

    public boolean ajouterEvent(Event e) {
        validate(e, false);
        eventDao.save(e);
        return true;
    }

    public boolean modifierEvent(Event e) {
        validate(e, true);
        eventDao.update(e);
        return true;
    }

    public boolean supprimerEvent(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID invalide");
        eventDao.delete(id);
        return true;
    }

    public List<Event> getAllEvents() {
        return eventDao.findAll();
    }

    private void validate(Event e, boolean needId) {
        if (needId && e.getId() <= 0) throw new IllegalArgumentException("Sélectionne un événement");
        if (e.getTitle() == null || e.getTitle().trim().isEmpty()) throw new IllegalArgumentException("Titre obligatoire");
        if (e.getEventDate() == null) throw new IllegalArgumentException("Date obligatoire");
        if (e.getEventTime() == null) throw new IllegalArgumentException("Heure obligatoire");
        if (e.getVenueId() <= 0) throw new IllegalArgumentException("Lieu obligatoire");
        if (e.getPrice() < 0) throw new IllegalArgumentException("Prix invalide");
    }
}
