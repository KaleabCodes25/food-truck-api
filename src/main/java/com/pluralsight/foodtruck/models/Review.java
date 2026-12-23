package com.pluralsight.foodtruck.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "review_id")
    private int reviewId;

    @Column(name = "truck_id")
    @NotNull(message = "Truck_id cannot be empty")
    private int truckId;

    @Column(name = "user_id")
    @NotNull(message = "user_id cannot be empty")
    private int userId;

    @Column(name = "rating")
    @NotNull(message = "rating cannot be empty")
    private int rating;

    @Column(name = "comment",length = 500)
    private String comment;

    public Review() {
    }

    public Review(int reviewId, int truckId, int userId, int rating, String comment) {
        this.reviewId = reviewId;
        this.truckId = truckId;
        this.userId = userId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getReview_id() {
        return reviewId;
    }

    public int getTruck_id() {
        return truckId;
    }

    public int getUser_id() {
        return userId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public void setReview_id(int review_id) {
        this.reviewId = review_id;
    }

    public void setTruck_id(int truck_id) {
        this.truckId = truck_id;
    }

    public void setUser_id(int user_id) {
        this.userId = user_id;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }


}
