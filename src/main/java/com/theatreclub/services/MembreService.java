package com.theatreclub.services;

import com.theatreclub.dao.MembreDao;
import com.theatreclub.dao.MembreDaoImpl;
import com.theatreclub.models.Membre;

import java.util.List;

public class MembreService {

    private final MembreDao membreDao = new MembreDaoImpl();

    public boolean ajouterMembre(Membre membre) {
        return membreDao.ajouterMembre(membre);
    }

    // 👇 PARTIE 7
    public List<Membre> getAllMembres() {
        return membreDao.getAllMembres();
    }
}
