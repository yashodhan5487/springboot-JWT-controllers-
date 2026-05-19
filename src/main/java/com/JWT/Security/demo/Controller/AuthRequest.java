package com.JWT.Security.demo.Controller;

import org.springframework.security.core.userdetails.UserDetails;

public class AuthRequest {

    private String username;
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

}