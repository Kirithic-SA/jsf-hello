package com.example.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

/**
 * Holds the user name typed on index.xhtml and the greeting built from it.
 */
@Named("userBean")
@RequestScoped
public class UserBean {

    private String username;
    private String greeting;

    public void submit() {
        if (username != null && !username.isBlank()) {
            greeting = "Hello, " + username.trim() + "! Welcome to JSF with PrimeFaces.";
        } else {
            greeting = null;
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getGreeting() {
        return greeting;
    }
}
