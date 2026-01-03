package com.ShareNest;

public class User {
    protected String name;
    protected String ic;
    protected String phoneNumber;
    protected String address;
    protected String role;

    public User(String name, String ic, String phoneNumber, String address, String role) {
        this.name = name;
        this.ic = ic;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.role = role;
    }

    // Getters and Setters to fix Assignment 1 feedback
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIc() { return ic; }
    public void setIc(String ic) { this.ic = ic; }
    public String getRole() { return role; }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Role: " + role);
    }
}