package com.example.demo.payload;

public class SignupRequest {

    private String username;
    private String email;
    private String password;

    // 🔹 Nouveau champ pour le rôle
    private String role;

    public SignupRequest() {}

    // 🔹 Getters et Setters pour username
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    // 🔹 Getters et Setters pour email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // 🔹 Getters et Setters pour password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // 🔹 Getters et Setters pour role
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}