package com.ridesync.model;

public class Rider {

    private int riderID;
    private String firstName;
    private String lastName;
    private String phone;

    public Rider() {
    }

    public Rider(int riderID, String firstName, String lastName, String phone) {
        setRiderID(riderID);
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
    }

    public int getRiderID() {
        return riderID;
    }

    public void setRiderID(int riderID) {
        if (riderID <= 0) {
            throw new IllegalArgumentException("Rider ID must be positive");
        }
        this.riderID = riderID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                "Phone must contain exactly 10 digits"
            );
        }
        this.phone = phone;
    }
}