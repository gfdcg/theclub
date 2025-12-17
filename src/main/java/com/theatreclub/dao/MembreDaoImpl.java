package com.theatreclub.dao;

import com.theatreclub.models.Membre;
import com.theatreclub.utils.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MembreDaoImpl implements MembreDao {

    @Override
    public boolean ajouterMembre(Membre membre) {
        String sql = "INSERT INTO membres(nom, role, telephone, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, membre.getNom());
            ps.setString(2, membre.getRole());
            ps.setString(3, membre.getTelephone());
            ps.setString(4, membre.getEmail());
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 👇 PARTIE 7
    @Override
    public List<Membre> getAllMembres() {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT * FROM membres";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Membre membre = new Membre(
                        rs.getString("nom"),
                        rs.getString("role"),
                        rs.getString("telephone"),
                        rs.getString("email")
                );
                membres.add(membre);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return membres;
    }
}
