//package com.hotel.booking.controller;
//
//import com.hotel.booking.model.Room;
//import com.hotel.booking.service.RoomService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/rooms")
//@CrossOrigin(origins = "*")
//public class RoomController {
//
//    // FIX: Inject RoomService instead of RoomRepository directly.
//    // Controllers should never talk to repositories — that's the service layer's job.
//    private final RoomService roomService;
//
//    public RoomController(RoomService roomService) {
//        this.roomService = roomService;
//    }
//
//    // GET /rooms — all rooms
//    @GetMapping
//    public List<Room> getAllRooms() {
//        return roomService.getAllRooms();
//    }
//
//    // GET /rooms/available — only available rooms
//    @GetMapping("/available")
//    public List<Room> getAvailableRooms() {
//        return roomService.getAvailableRooms();
//    }
//
//    // GET /rooms/available?type=DELUXE — available rooms filtered by type
//    @GetMapping("/available/type/{roomType}")
//    public List<Room> getAvailableRoomsByType(@PathVariable String roomType) {
//        return roomService.getAvailableRoomsByType(roomType);
//    }
//
//    // POST /rooms — add a new room
//    @PostMapping
//    public Room addRoom(@RequestBody Room room) {
//        return roomService.addRoom(room);
//    }
//}
package com.hotel.booking.controller;

import com.hotel.booking.model.Room;
import com.hotel.booking.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    // FIX: Inject RoomService instead of RoomRepository directly.
    // Controllers should never talk to repositories — that's the service layer's job.
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // GET /rooms — all rooms
    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    // GET /rooms/available — only available rooms
    @GetMapping("/available")
    public List<Room> getAvailableRooms() {
        return roomService.getAvailableRooms();
    }

    // GET /rooms/available?type=DELUXE — available rooms filtered by type
    @GetMapping("/available/type/{roomType}")
    public List<Room> getAvailableRoomsByType(@PathVariable String roomType) {
        return roomService.getAvailableRoomsByType(roomType);
    }

    // POST /rooms — add a new room
    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return roomService.addRoom(room);
    }
}