package com.hotel_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel_management.dtos.HotelDto;
import com.hotel_management.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {
	

    @Autowired
    private HotelService hotelService;

    @PostMapping("/add")
    public ResponseEntity<HotelDto> saveHotel(@RequestBody HotelDto hotelDto) {

    	HotelDto response = hotelService.saveHotel(hotelDto);

        return ResponseEntity.ok(response);
    }
}
