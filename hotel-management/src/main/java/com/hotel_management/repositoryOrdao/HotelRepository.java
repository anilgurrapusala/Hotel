package com.hotel_management.repositoryOrdao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel_management.modeOrEntity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long>{

}
