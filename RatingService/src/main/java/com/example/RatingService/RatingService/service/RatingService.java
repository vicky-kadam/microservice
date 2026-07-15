package com.example.RatingService.RatingService.service;

import com.example.RatingService.RatingService.entities.Rating;

import java.util.List;

public interface RatingService {
    //create
    Rating create(Rating rating);

    //get all Ratings

    List<Rating> getAllRating();

    // get Rating By HotelId
    List<Rating> getRatingByHotelId(Long hotelId);

    //get Rating By userId

    List<Rating> getRatingByUserId(Long userId);
}
