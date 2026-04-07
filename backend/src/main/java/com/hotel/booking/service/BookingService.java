package com.hotel.booking.service;

import com.hotel.booking.dto.BookingRequestDTO;
import com.hotel.booking.dto.BookingResponseDTO;
import com.hotel.booking.exception.BookingException;
import com.hotel.booking.exception.ResourceNotFoundException;
import com.hotel.booking.model.Booking;
import com.hotel.booking.model.Guest;
import com.hotel.booking.model.Room;
import com.hotel.booking.repository.BookingRepository;
import com.hotel.booking.repository.RoomRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final EmailService emailService;
    private final PricingService pricingService;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository,
                          EmailService emailService,
                          PricingService pricingService) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.emailService = emailService;
        this.pricingService = pricingService;
    }

    // 🔹 CREATE BOOKING
    public BookingResponseDTO createBooking(BookingRequestDTO request) {

        // 1. Get room
        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        // 2. Check availability
        if (!room.isAvailable()) {
            throw new BookingException("Room not available");
        }

        // 3. Create guest
        Guest guest = new Guest();
        guest.setName(request.getGuestName());
        guest.setEmail(request.getGuestEmail());

        // 4. Calculate price
        double totalPrice = pricingService.calculatePrice(
                room.getPrice(),
                request.getCheckInDate(),
                request.getCheckOutDate(),
                room.getRoomType()
        );

        // 5. Create booking
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuest(guest);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setTotalPrice(totalPrice);

        // 6. Save booking
        Booking savedBooking = bookingRepository.save(booking);

        // 7. Update room availability
        room.setAvailable(false);
        roomRepository.save(room);

        // 8. Email simulation
        emailService.sendBookingConfirmation(guest.getEmail());

        // 9. Response DTO
        BookingResponseDTO response = new BookingResponseDTO();
        response.setBookingId(savedBooking.getId());
        response.setGuestName(savedBooking.getGuest().getName());
        response.setRoomNumber(savedBooking.getRoom().getRoomNumber());
        response.setRoomType(savedBooking.getRoom().getRoomType());
        response.setTotalPrice(savedBooking.getTotalPrice());
        response.setMessage("Booking Confirmed!");

        return response;
    }

    // CANCEL BOOKING
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));


        Room room = booking.getRoom();
        room.setAvailable(true); // make room available again
        roomRepository.save(room);

        bookingRepository.delete(booking);
    }

    // GET BOOKING BY ROOM ID (USED IN UI)
    public Booking getBookingByRoomId(Long roomId) {

        return bookingRepository.findByRoom_Id(roomId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
}