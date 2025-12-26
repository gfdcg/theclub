package com.theatreclub.dao;

import com.theatreclub.models.Membre;
import java.util.List;

public interface MembreDao {
    boolean save(Membre m);
    boolean update(Membre m);
    boolean delete(int id);
    List<Membre> findAll();
}