package com.theatreclub.services;

import com.theatreclub.dao.AuthDao;
import com.theatreclub.dao.AuthDaoImpl;

public class AuthService {

    private AuthDao dao = new AuthDaoImpl();

    public boolean login(String user, String pass) {
        return dao.login(user, pass) != null;
    }
}
