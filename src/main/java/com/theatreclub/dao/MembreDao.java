package com.theatreclub.dao;

import com.theatreclub.models.Membre;
import java.util.List;

public interface MembreDao {

    boolean ajouterMembre(Membre membre);

    List<Membre> getAllMembres();   // 👈 PARTIE 7
}
