package com.example.HotelService.HotelService.service;

import com.example.HotelService.HotelService.entities.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface HotelService {
    // create
    Hotel createHotel(Hotel hotel);

    // getAllHotels

    List<Hotel> getAllHotel();

    //getHotelById

    Hotel getHotelById(Long hotelId);

}
