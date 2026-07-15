package com.example.user.service.UserService.service.impl;

import com.example.user.service.UserService.entities.Hotel;
import com.example.user.service.UserService.entities.Rating;
import com.example.user.service.UserService.entities.User;
import com.example.user.service.UserService.exception.ResourceNotFoundException;
import com.example.user.service.UserService.external.services.HotelService;
import com.example.user.service.UserService.external.services.RatingService;
import com.example.user.service.UserService.repository.UserRepoistory;
import com.example.user.service.UserService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepoistory userRepoistory;
    private final RatingService rartingService;
    private final HotelService hotelService;


    @Override
    public User saveUser(User user) {
        return userRepoistory.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepoistory.findAll();
    }

    @Override
    public User getUserById(Long userId) {
        User user = userRepoistory.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user with in this id not found on server" + userId));
        List<Rating> ratings = rartingService.getRatingBYUserId(user.getUserId());
        List<Rating> ratingList = ratings.stream().map(rating -> {
            Hotel hotel  = hotelService.getHotelById(rating.getHotelId());
            rating.setHotel(hotel);
            return rating;
        }).collect(Collectors.toList());


        user.setRatings(ratingList);
        return user;
    }


}
