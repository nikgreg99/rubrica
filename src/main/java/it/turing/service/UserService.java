package it.turing.service;

import it.turing.model.User;

public class UserService {

    private final User user;

    public UserService() {
        this.user = new User();
        user.setUsername("admin");
        // Hardcoded password for demo purposes only
        user.setPassword("admin");
    }

    // Basic authentication: do not expose sensitive information
    public boolean authenticate(String username, String password){
        return username.equals(user.getUsername()) && password.equals(user.getPassword());
    }



}
