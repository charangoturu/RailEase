package com.railease.service;

import com.railease.dao.UserDAO;
import com.railease.model.User;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public boolean register(String name, String email, String password){
        User user = new User(name, email, password);
        return userDAO.registerUser(user);
    }

    public User login(String email, String password) {
        return userDAO.loginUser(email, password);
    }

}
