package com.hotel_management.dtos;

import com.hotel_management.modeOrEntity.Room;

public class RoomDto {

  
    private Long roomId;

    private String roomNumber;
    private String roomType;
    private Long price;
   
	public RoomDto() {
		super();
	}
	public RoomDto(Room room) {
		super();
		this.roomId = room.getRoomId();
		this.roomNumber = room.getRoomNumber();
		this.roomType = room.getRoomType();
		this.price = room.getPrice();
	
	}
	public Long getRoomId() {
		return roomId;
	}
	public void setRoomId(Long roomId) {
		this.roomId = roomId;
	}
	public String getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public Long getPrice() {
		return price;
	}
	public void setPrice(Long price) {
		this.price = price;
	}
	
    
    
}
