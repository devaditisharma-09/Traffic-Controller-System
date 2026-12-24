package com.traffic.model;

public class User {
    private int id;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String role;

    public User() {}
    public User(String fullName, String email, String password, String phone, String role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.role = role;
    }

}
