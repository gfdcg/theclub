package com.theatreclub.dao;

import com.theatreclub.models.Membre;
import com.theatreclub.utils.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembreDaoImpl implements MembreDao {

    @Override
    public boolean save(Membre m) {
        String sql = "INSERT INTO membres(nom, role, telephone, email) VALUES(?,?,?,?)";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getNom());
            ps.setString(2, m.getRole());
            ps.setString(3, m.getTelephone());
            ps.setString(4, m.getEmail());

            int rows = ps.executeUpdate();

            // ✅ récupérer l'id auto
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) m.setId(rs.getInt(1));
                return true;
            }
            return false;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean update(Membre m) {
        String sql = "UPDATE membres SET nom=?, role=?, telephone=?, email=? WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setString(2, m.getRole());
            ps.setString(3, m.getTelephone());
            ps.setString(4, m.getEmail());
            ps.setInt(5, m.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM membres WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Membre> findAll() {
        String sql = "SELECT id, nom, role, telephone, email FROM membres ORDER BY id DESC";
        List<Membre> list = new ArrayList<>();

        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Membre(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("role"),
                        rs.getString("telephone"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        return list;
    }
}