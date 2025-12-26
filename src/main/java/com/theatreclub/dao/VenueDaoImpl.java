package com.theatreclub.dao;

import com.theatreclub.models.Venue;
import com.theatreclub.utils.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenueDaoImpl implements VenueDao {

    @Override
    public void save(Venue venue) {
        String sql = "INSERT INTO venues (name, address, capacity) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, venue.getName());
            ps.setString(2, venue.getAddress());
            ps.setInt(3, venue.getCapacity());
            ps.executeUpdate();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Venue venue) {
        String sql = "UPDATE venues SET name=?, address=?, capacity=? WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, venue.getName());
            ps.setString(2, venue.getAddress());
            ps.setInt(3, venue.getCapacity());
            ps.setInt(4, venue.getId());
            ps.executeUpdate();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM venues WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Venue> findAll() {
        List<Venue> list = new ArrayList<>();
        String sql = "SELECT id, name, address, capacity FROM venues ORDER BY id DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venue v = new Venue();
                v.setId(rs.getInt("id"));
                v.setName(rs.getString("name"));
                v.setAddress(rs.getString("address"));
                v.setCapacity(rs.getInt("capacity"));
                list.add(v);
            }



        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}
