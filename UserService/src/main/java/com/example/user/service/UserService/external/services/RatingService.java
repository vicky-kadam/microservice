package com.example.user.service.UserService.external.services;

import com.example.user.service.UserService.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Component
@FeignClient(name = "RATING-SERVICE")
public interface RatingService {
    @GetMapping("rating/user/{userid}")
    List<Rating> getRatingBYUserId(@PathVariable Long userid);
}
