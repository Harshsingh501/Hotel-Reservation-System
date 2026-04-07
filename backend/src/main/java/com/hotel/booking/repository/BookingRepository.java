package com.hotel.booking.repository;
import java.util.List;
import com.hotel.booking.model.Booking;
import com.hotel.booking.model.SeasonalPricing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByRoom_Id(Long roomId);

}



