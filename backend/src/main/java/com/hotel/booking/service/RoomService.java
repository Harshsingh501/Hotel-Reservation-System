package com.hotel.booking.service;

import com.hotel.booking.model.Room;
import com.hotel.booking.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // NEW: Get only available rooms
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailableTrue();
    }

    // NEW: Filter by type
    public List<Room> getAvailableRoomsByType(String roomType) {
        return roomRepository.findByRoomTypeAndAvailableTrue(roomType);
    }
}