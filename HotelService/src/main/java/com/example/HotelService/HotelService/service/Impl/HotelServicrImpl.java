package com.example.HotelService.HotelService.service.Impl;

import com.example.HotelService.HotelService.entities.Hotel;
import com.example.HotelService.HotelService.exception.ResourceNotFoundException;
import com.example.HotelService.HotelService.repository.HotelRepository;
import com.example.HotelService.HotelService.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelServicrImpl implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotel() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotelById(Long hotelId) {
         return hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("hotel not found with this id"));
    }
}
