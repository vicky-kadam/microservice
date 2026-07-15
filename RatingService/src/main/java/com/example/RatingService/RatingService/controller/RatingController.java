package com.example.RatingService.RatingService.controller;

import com.example.RatingService.RatingService.entities.Rating;
import com.example.RatingService.RatingService.service.impl.RatingServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rating")
@RequiredArgsConstructor
public class RatingController {
    private final RatingServiceImpl ratingService;

    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating){
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.create(rating));
    }
    @GetMapping("/ratings")
    public ResponseEntity<List<Rating>> getAllRatings(){
        return ResponseEntity.ok(ratingService.getAllRating());
    }
    @GetMapping("/user/{userid}")
    public ResponseEntity<List<Rating>> getRatingBYUserId(@PathVariable Long userid){
        return ResponseEntity.ok(ratingService.getRatingByUserId(userid));

    }

    @GetMapping("/hotel/{hotelid}")
    public ResponseEntity<List<Rating>> getRatingByHotelId(@PathVariable("hotelid") Long hotelId){
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }

}
