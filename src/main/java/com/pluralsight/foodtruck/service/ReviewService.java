package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;

    public ReviewService(ReviewRepository reviewRepository, UserService userService) {
        this.reviewRepository = reviewRepository;
        this.userService = userService;
    }

    // get all reviews
    public List<Review> getAll(){
        return reviewRepository.findAll();

    }


    // get review by Id

    public Review getById(int id){

        return reviewRepository.findById(id).orElse(null);

    }
    // get review by truckId
    public List<Review> getByTruckId(int truckId){
        return reviewRepository.findByTruckId(truckId);
    }

    // create a review
    public Review create(Review review,String username){
        // check if the new review matches the requirement
        if(review.getRating()<1 || review.getRating()>5){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Rating must be between 1 and 5.");
        }

        // get the user's Id
        int userId = userService.getIdByUsername(username);

        if(userId == -1){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found!");
        }

        // Assign the actual userId
        review.setUser_id(userId);

        review.setReview_id(0);
        return reviewRepository.save(review);
    }


}