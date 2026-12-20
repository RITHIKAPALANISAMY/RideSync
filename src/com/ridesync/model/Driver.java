package com.ridesync.model;

public class Driver {

    private int driverID;
    private String firstName;
    private String lastName;
    private int vehicleID;
    private String status;

    public Driver() {
    }

    public Driver(int driverID, String firstName, String lastName,
                  int vehicleID, String status) {

        setDriverID(driverID);
        setFirstName(firstName);
        setLastName(lastName);
        setVehicleID(vehicleID);
        setStatus(status);
    }

    public int getDriverID() {
        return driverID;
    }

    public void setDriverID(int driverID) {
        if (driverID <= 0) {
            throw new IllegalArgumentException("Driver ID must be positive");
        }
        this.driverID = driverID;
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

    public int getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(int vehicleID) {
        if (vehicleID <= 0) {
            throw new IllegalArgumentException("Vehicle ID must be positive");
        }
        this.vehicleID = vehicleID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null ||
            !(status.equalsIgnoreCase("Online") ||
              status.equalsIgnoreCase("Offline") ||
              status.equalsIgnoreCase("OnTrip"))) {

            throw new IllegalArgumentException(
                "Status must be Online, Offline, or OnTrip"
            );
        }
        this.status = status;
    }
}