package com.hotel_management.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel_management.dtos.HotelDto;
import com.hotel_management.dtos.RoomDto;
import com.hotel_management.modeOrEntity.Hotel;
import com.hotel_management.modeOrEntity.Room;
import com.hotel_management.repositoryOrdao.HotelRepository;
import com.hotel_management.service.HotelService;
@Service
public class HotelServiceImpl implements HotelService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private HotelRepository hotelRepository;

	@Override
	@Transactional(rollbackFor = Exception.class)
	public HotelDto saveHotel(HotelDto hotelDto) {
		Hotel hotel =	modelMapper.map(hotelDto, Hotel.class);
		List<Room> roomList = new ArrayList<>();
		if (hotelDto.getRooms() != null) {
			for (RoomDto roomDtoFromInput: hotelDto.getRooms()) {
				Room room  = modelMapper.map(roomDtoFromInput, Room.class);
				room.setHotel(hotel);              
				roomList.add(room);
			}
		}
		hotel.setRooms(roomList);
		
		Hotel savedHotel = hotelRepository.save(hotel);
		return modelMapper.map(savedHotel, HotelDto.class);

	}

}
