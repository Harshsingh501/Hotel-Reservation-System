package com.hotel.booking.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendBookingConfirmation(String email) {

        // Simulate email sending
        System.out.println(" Email sent to: " + email);
        System.out.println(" Booking Confirmed!");
    }
}