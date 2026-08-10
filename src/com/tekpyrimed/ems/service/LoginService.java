package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.exception.InvalidLoginException;
import com.tekpyrimed.ems.model.User;
import com.tekpyrimed.ems.util.ApplicationConstants;

import java.util.ArrayList;
import java.util.List;

public class LoginService {

    private final List<User> users;

    public LoginService() {

        users = new ArrayList<>();

        users.add(new User("admin", "admin123"));
        users.add(new User("john", "john123"));
        users.add(new User("siva", "siva123"));
    }



    public boolean login(String username, String password) {

        String storedPassword = ApplicationConstants.USERS.get(username);

        if (storedPassword != null && storedPassword.equals(password)) {
            return true;
        }

        throw new InvalidLoginException(
                "Invalid Username Or Password"
        );
    }

    public int getMaxLoginAttempts() {

        return ApplicationConstants.MAX_LOGIN_ATTEMPTS;
    }
}