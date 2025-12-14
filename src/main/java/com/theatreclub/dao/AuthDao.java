package com.theatreclub.dao;

import com.theatreclub.models.ResponsableDuClub;

public interface AuthDao {
    ResponsableDuClub login(String user, String pass);
}
