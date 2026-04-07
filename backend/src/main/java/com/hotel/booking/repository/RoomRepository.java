package com.hotel.booking.repository;

import com.hotel.booking.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // Custom query method
    List<Room> findByAvailableTrue();

    // Filter by type + available
    List<Room> findByRoomTypeAndAvailableTrue(String roomType);
}