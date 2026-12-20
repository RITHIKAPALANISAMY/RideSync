package com.ridesync.model;

import java.time.LocalDateTime;

public class LocationPing {

    private long pingID;
    private int driverID;
    private double latitude;
    private double longitude;
    private LocalDateTime recordedAt;

    public LocationPing() {
    }

    public LocationPing(long pingID, int driverID, double latitude,
                        double longitude, LocalDateTime recordedAt) {

        setPingID(pingID);
        setDriverID(driverID);
        setLatitude(latitude);
        setLongitude(longitude);
        setRecordedAt(recordedAt);
    }

    public long getPingID() {
        return pingID;
    }

    public void setPingID(long pingID) {
        if (pingID <= 0) {
            throw new IllegalArgumentException("Ping ID must be positive");
        }
        this.pingID = pingID;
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

    public double getLatitude() {
        if (!Double.isFinite(latitude)) {
            throw new IllegalArgumentException("Latitude must be a finite number");
        }
        return latitude;
    }

    public void setLatitude(double latitude) {
        if (!Double.isFinite(latitude) || latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException(
                "Latitude must be between -90 and 90"
            );
        }
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        if (!Double.isFinite(longitude) ||
            longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException(
                "Longitude must be between -180 and 180"
            );
        }
        this.longitude = longitude;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        if (recordedAt == null) {
            throw new IllegalArgumentException("Recorded time cannot be null");
        }
        this.recordedAt = recordedAt;
    }
}