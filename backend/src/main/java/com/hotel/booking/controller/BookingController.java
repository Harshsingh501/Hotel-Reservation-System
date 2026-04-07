//package com.hotel.booking.controller;
//
//import com.hotel.booking.dto.BookingRequestDTO;
//import com.hotel.booking.dto.BookingResponseDTO;
//import com.hotel.booking.model.Booking;
//import com.hotel.booking.service.BookingService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/booking")
//@CrossOrigin(origins = "*")
//public class BookingController {
//
//    private final BookingService bookingService;
//
//    public BookingController(BookingService bookingService) {
//        this.bookingService = bookingService;
//    }
//
//    //  Create Booking
//    @PostMapping
//    public BookingResponseDTO createBooking(@RequestBody BookingRequestDTO request) {
//        return bookingService.createBooking(request);
//    }
//
//    //  Cancel Booking (using bookingId)
//    @DeleteMapping("/booking/{id}")
//    public String cancelBooking(@PathVariable Long id) {
//        bookingService.cancelBooking(id);
//        return "Booking cancelled successfully";
//    }
//
//
//    @GetMapping("/room/{roomId}")
//    public Booking getBookingByRoom(@PathVariable Long roomId) {
//        return bookingService.getBookingByRoomId(roomId);
//    }
//}
package com.hotel.booking.controller;

import com.hotel.booking.dto.BookingRequestDTO;
import com.hotel.booking.dto.BookingResponseDTO;
import com.hotel.booking.model.Booking;
import com.hotel.booking.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // POST /booking — Create a new booking
    @PostMapping
    public BookingResponseDTO createBooking(@RequestBody BookingRequestDTO request) {
        return bookingService.createBooking(request);
    }

    // DELETE /booking/{id} — Cancel a booking
    // BUG FIX: was @DeleteMapping("/booking/{id}") which made the path /booking/booking/{id}
    @DeleteMapping("/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "Booking cancelled successfully";
    }

    // GET /booking/room/{roomId} — Get booking by room
    @GetMapping("/room/{roomId}")
    public Booking getBookingByRoom(@PathVariable Long roomId) {
        return bookingService.getBookingByRoomId(roomId);
    }
}