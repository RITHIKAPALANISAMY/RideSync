package com.ridesync.model;

public class Vehicle {

    private int vehicleID;
    private String plateNumber;
    private String model;

    public Vehicle() {

    }

    public Vehicle(int vehicleID, String plateNumber, String model) {
        setVehicleID(vehicleID);
        setPlateNumber(plateNumber);
        setModel(model);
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

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        if (plateNumber == null || plateNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Plate number cannot be empty");
        }
        this.plateNumber = plateNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle model cannot be empty");
        }
        this.model = model;
    }
}