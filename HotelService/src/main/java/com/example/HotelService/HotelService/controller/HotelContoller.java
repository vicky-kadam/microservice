package com.example.HotelService.HotelService.controller;

import com.example.HotelService.HotelService.entities.Hotel;
import com.example.HotelService.HotelService.service.Impl.HotelServicrImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/hotels")
public class HotelContoller {
    private final HotelServicrImpl hotelServicr;
    //create
    @PostMapping()
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelServicr.createHotel(hotel));
    }

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels(){
        return ResponseEntity.ok(hotelServicr.getAllHotel());
    }
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable Long hotelId){
        return ResponseEntity.ok(hotelServicr.getHotelById(hotelId));
    }
}
