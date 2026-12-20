
package com.ridesync.model;

public class RideSyncDemo {

    public static void main(String[] args) {

        Rider rider = new Rider(1, "Rithika", "P", "9876543210");

        System.out.println("RIDER DETAILS");
        System.out.println("ID: " + rider.getRiderID());
        System.out.println("Name: " + rider.getFirstName() + " " + rider.getLastName());
        System.out.println("Phone: " + rider.getPhone());

        Driver driver = new Driver(1, "Arun", "Kumar", 1, "Online");

        System.out.println("\nDRIVER DETAILS");
        System.out.println("ID: " + driver.getDriverID());
        System.out.println("Name: " + driver.getFirstName() + " " + driver.getLastName());
        System.out.println("Status: " + driver.getStatus());

        driver.setStatus("OnTrip");
        System.out.println("Updated Status: " + driver.getStatus());

        try {
            rider.setPhone("123");
        } catch (IllegalArgumentException e) {
            System.out.println("\nValidation Error: " + e.getMessage());
        }
    }
}
