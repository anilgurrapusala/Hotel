package com.hotel_management.dtos;

import java.util.List;

import com.hotel_management.modeOrEntity.Hotel;

public class HotelDto {

	 private Long hotelId;

	    private String hotelName;
	    private String location;
	    private int rating;
	    private List<RoomDto> rooms;
		public HotelDto() {
			super();
		}
		public HotelDto(Hotel hotel) {
			super();
			this.hotelId = hotel.getHotelId();
			this.hotelName = hotel.getHotelName();
			this.location = hotel.getLocation();
			this.rating = hotel.getRating();
		}
		public Long getHotelId() {
			return hotelId;
		}
		public void setHotelId(Long hotelId) {
			this.hotelId = hotelId;
		}
		public String getHotelName() {
			return hotelName;
		}
		public void setHotelName(String hotelName) {
			this.hotelName = hotelName;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public int getRating() {
			return rating;
		}
		public void setRating(int rating) {
			this.rating = rating;
		}
		public List<RoomDto> getRooms() {
			return rooms;
		}
		public void setRooms(List<RoomDto> rooms) {
			this.rooms = rooms;
		}
	    
	    
	
}
