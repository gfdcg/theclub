package com.theatreclub.dao;

import com.theatreclub.models.Event;
import com.theatreclub.utils.DbConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class EventDaoImpl implements EventDao {

    @Override
    public void save(Event e) {
        String sql = "INSERT INTO events(title, event_date, event_time, venue_id, price) VALUES(?,?,?,?,?)";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getTitle());
            ps.setDate(2, Date.valueOf(e.getEventDate()));
            ps.setTime(3, Time.valueOf(e.getEventTime()));
            ps.setInt(4, e.getVenueId());
            ps.setDouble(5, e.getPrice());
            ps.executeUpdate();


        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void update(Event e) {
        String sql = "UPDATE events SET title=?, event_date=?, event_time=?, venue_id=?, price=? WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getTitle());
            ps.setDate(2, Date.valueOf(e.getEventDate()));
            ps.setTime(3, Time.valueOf(e.getEventTime()));
            ps.setInt(4, e.getVenueId());
            ps.setDouble(5, e.getPrice());
            ps.setInt(6, e.getId());
            ps.executeUpdate();


        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM events WHERE id=?";
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public List<Event> findAll() {
        // on join venues pour avoir venueName dans le tableau
        String sql = """
            SELECT e.id, e.title, e.event_date, e.event_time, e.venue_id, v.name AS venue_name, e.price
            FROM events e
            JOIN venues v ON v.id = e.venue_id
            ORDER BY e.event_date DESC, e.event_time DESC
        """;

        List<Event> list = new ArrayList<>();
        try (Connection cn = DbConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                LocalDate d = rs.getDate("event_date").toLocalDate();
                LocalTime t = rs.getTime("event_time").toLocalTime();
                int venueId = rs.getInt("venue_id");
                String venueName = rs.getString("venue_name");
                double price = rs.getDouble("price");

                list.add(new Event(id, title, d, t, venueId, venueName, price));
            }


        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
}
