package com.hotel_management.repositoryOrdao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel_management.modeOrEntity.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{

}
