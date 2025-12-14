package com.theatreclub.dao;

import com.theatreclub.models.ResponsableDuClub;
import com.theatreclub.utils.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthDaoImpl implements AuthDao {

    @Override
    public ResponsableDuClub login(String user, String pass) {

        String sql = "SELECT * FROM admins WHERE username=? AND password=?";

        try (Connection c = DbConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ResponsableDuClub r = new ResponsableDuClub();
                r.setId(rs.getInt("id"));
                r.setUsername(rs.getString("username"));
                return r;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
