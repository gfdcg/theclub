package com.theatreclub.dao;

import com.theatreclub.models.Reservation;
import com.theatreclub.utils.DbConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReservationDaoImpl implements ReservationDao {

    @Override
    public void save(Reservation r) {
        String sql = "INSERT INTO reservations(event_id, membre_id, nb_places, status) VALUES(?,?,?,?)";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, r.getEventId());
            ps.setInt(2, r.getMembreId());
            ps.setInt(3, r.getNbPlaces());
            ps.setString(4, r.getStatus());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Reservation r) {
        String sql = "UPDATE reservations SET event_id=?, membre_id=?, nb_places=?, status=? WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, r.getEventId());
            ps.setInt(2, r.getMembreId());
            ps.setInt(3, r.getNbPlaces());
            ps.setString(4, r.getStatus());
            ps.setInt(5, r.getId());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM reservations WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Reservation> findAll() {
        String sql = """
            SELECT r.id, r.event_id, e.title AS event_title,
                   r.membre_id, m.nom AS membre_nom,
                   r.nb_places, r.reserved_at, r.status
            FROM reservations r
            JOIN events e ON e.id = r.event_id
            JOIN membres m ON m.id = r.membre_id
            ORDER BY r.reserved_at DESC
        """;

        List<Reservation> list = new ArrayList<>();
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int eventId = rs.getInt("event_id");
                String eventTitle = rs.getString("event_title");
                int membreId = rs.getInt("membre_id");
                String membreNom = rs.getString("membre_nom");
                int nb = rs.getInt("nb_places");

                Timestamp ts = rs.getTimestamp("reserved_at");
                LocalDateTime reservedAt = (ts != null) ? ts.toLocalDateTime() : null;

                String status = rs.getString("status");

                list.add(new Reservation(id, eventId, eventTitle, membreId, membreNom, nb, reservedAt, status));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public int totalReservedPlacesForEvent(int eventId) {
        String sql = "SELECT COALESCE(SUM(nb_places),0) AS total FROM reservations WHERE event_id=? AND status='CONFIRMED'";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("total");
            }
            return 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
