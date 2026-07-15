    package com.example.HotelService.HotelService.exception;

import com.example.HotelService.HotelService.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
        public ResponseEntity<ApiResponse> handleResourceNotException(ResourceNotFoundException ex){
            ApiResponse apiResponse = ApiResponse.builder()
                    .message("This hotel not found with this id")
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .build();
            return ResponseEntity.ok(apiResponse);
        }
}
