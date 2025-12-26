package com.theatreclub.services;

import com.theatreclub.dao.MembreDao;
import com.theatreclub.dao.MembreDaoImpl;
import com.theatreclub.models.Membre;

import java.util.List;

public class MembreService {

    private final MembreDao membreDao = new MembreDaoImpl();

    public boolean ajouterMembre(Membre m) {
        validate(m);
        membreDao.save(m);
        return true;
    }

    public boolean modifierMembre(Membre m) {
        if (m.getId() <= 0) throw new IllegalArgumentException("Sélectionne un membre (ID invalide).");
        validate(m);
        membreDao.update(m);
        return true;
    }

    public boolean supprimerMembre(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID invalide.");
        membreDao.delete(id);
        return true;
    }

    public List<Membre> getAllMembres() {
        return membreDao.findAll();
    }

    private void validate(Membre m) {
        if (m.getNom() == null || m.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        // optionnel (tu peux rendre obligatoire si tu veux)
        if (m.getEmail() != null && !m.getEmail().trim().isEmpty() && !m.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
    }
}