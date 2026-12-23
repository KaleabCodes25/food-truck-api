package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin
public class ReviewController {

    private final ReviewService reviewService;


    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }


    // get all reviews or filter by truckId
    @GetMapping
    @PreAuthorize("permitAll()")
    public List<Review> getAll(@RequestParam(required = false) Integer truckId){
        if(truckId != null){
            return reviewService.getByTruckId(truckId);
        }

        return reviewService.getAll();
    }

    // get review by id
    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    public Review getById(@PathVariable int id){
        Review review = reviewService.getById(id);

        if(review == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review found with id" + id);
        }
        return review;
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Review> create(@RequestBody Review review, Authentication authentication){
        Review newReview = reviewService.create(review,authentication.getName());


        return ResponseEntity.status(HttpStatus.CREATED).body(newReview);
    }

}
