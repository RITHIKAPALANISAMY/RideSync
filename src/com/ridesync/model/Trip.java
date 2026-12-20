package com.ridesync.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Trip {

    private int tripID;
    private int riderID;
    private int driverID;
    private LocalDateTime requestedAt;
    private LocalDateTime matchedAt;
    private String status;
    private BigDecimal fare;

    public Trip() {
    }

    public Trip(int tripID, int riderID, int driverID,
                LocalDateTime requestedAt, LocalDateTime matchedAt,
                String status, BigDecimal fare) {

        setTripID(tripID);
        setRiderID(riderID);
        setDriverID(driverID);
        setRequestedAt(requestedAt);
        setMatchedAt(matchedAt);
        setStatus(status);
        setFare(fare);
    }

    public int getTripID() {
        return tripID;
    }

    public void setTripID(int tripID) {
        if (tripID <= 0) {
            throw new IllegalArgumentException("Trip ID must be positive");
        }
        this.tripID = tripID;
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

    public int getDriverID() {
        return driverID;
    }

    public void setDriverID(int driverID) {
        if (driverID <= 0) {
            throw new IllegalArgumentException("Driver ID must be positive");
        }
        this.driverID = driverID;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(LocalDateTime requestedAt) {
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested time cannot be null");
        }
        this.requestedAt = requestedAt;
    }

    public LocalDateTime getMatchedAt() {
        return matchedAt;
    }

    public void setMatchedAt(LocalDateTime matchedAt) {
        if (matchedAt != null && requestedAt != null &&
            matchedAt.isBefore(requestedAt)) {
            throw new IllegalArgumentException(
                "Matched time cannot be before requested time"
            );
        }
        this.matchedAt = matchedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Trip status cannot be empty");
        }
        this.status = status;
    }

    public BigDecimal getFare() {
        return fare;
    }

    public void setFare(BigDecimal fare) {
        if (fare != null && fare.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Fare cannot be negative");
        }
        this.fare = fare;
    }
}