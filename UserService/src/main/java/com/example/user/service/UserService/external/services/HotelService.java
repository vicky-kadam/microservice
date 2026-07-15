package com.example.user.service.UserService.external.services;

import com.example.user.service.UserService.entities.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelService {
    @GetMapping("hotels/{hotelId}")
    Hotel getHotelById(@PathVariable Long hotelId);
}
