package com.ridesync.model;

public class Rating {

    private int ratingID;
    private int tripID;
    private int stars;
    private String comment;

    public Rating() {
    }

    public Rating(int ratingID, int tripID, int stars, String comment) {
        setRatingID(ratingID);
        setTripID(tripID);
        setStars(stars);
        setComment(comment);
    }

    public int getRatingID() {
        return ratingID;
    }

    public void setRatingID(int ratingID) {
        if (ratingID <= 0) {
            throw new IllegalArgumentException("Rating ID must be positive");
        }
        this.ratingID = ratingID;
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

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException(
                "Rating must be between 1 and 5 stars"
            );
        }
        this.stars = stars;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        if (comment != null && comment.length() > 200) {
            throw new IllegalArgumentException(
                "Comment cannot exceed 200 characters"
            );
        }
        this.comment = comment;
    }
}