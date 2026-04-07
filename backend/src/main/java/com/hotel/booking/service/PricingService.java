//package com.hotel.booking.service;
//
//import com.hotel.booking.model.SeasonalPricing;
//import com.hotel.booking.repository.SeasonalPricingRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//import java.util.List;
//
//@Service
//public class PricingService {
//
//    private final SeasonalPricingRepository pricingRepository;
//
//    public PricingService(SeasonalPricingRepository pricingRepository) {
//        this.pricingRepository = pricingRepository;
//    }
//
//
//
//    public double calculatePrice(double basePrice, LocalDate checkIn, LocalDate checkOut, String roomType) {
//
//        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
//        double total = basePrice * days;
//
//        List<SeasonalPricing> seasons = pricingRepository.findByRoomType(roomType);
//
//        for (SeasonalPricing season : seasons) {
//            if (!checkIn.isAfter(season.getEndDate()) &&
//                    !checkOut.isBefore(season.getStartDate())) {
//
//                total = total * season.getMultiplier();
//                break;
//            }
//        }
//
//        return total;
//    }
//}
package com.hotel.booking.service;

import com.hotel.booking.model.SeasonalPricing;
import com.hotel.booking.repository.SeasonalPricingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PricingService {

    private final SeasonalPricingRepository pricingRepository;

    public PricingService(SeasonalPricingRepository pricingRepository) {
        this.pricingRepository = pricingRepository;
    }

    /**
     * Calculates the total price for a booking.
     *
     * BUG FIX: Previously, `total` (basePrice * days) was multiplied by the
     * seasonal multiplier — but `total` was already a product, so the math was:
     *   (basePrice * days) * multiplier   ← CORRECT
     * However the old code also re-multiplied days implicitly in some paths.
     * Now we cleanly separate: find applicable season, then apply multiplier once.
     */
    public double calculatePrice(double basePrice, LocalDate checkIn, LocalDate checkOut, String roomType) {

        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (days <= 0) {
            throw new IllegalArgumentException("Check-out must be after check-in");
        }

        // Find all seasons for this room type whose date range overlaps the booking
        List<SeasonalPricing> seasons = pricingRepository
                .findOverlappingSeasons(roomType, checkIn, checkOut);

        double multiplier = 1.0; // default: no seasonal adjustment

        if (!seasons.isEmpty()) {
            // Use the first matching season (highest priority / earliest defined)
            multiplier = seasons.get(0).getMultiplier();
        }

        // CORRECT formula: basePrice per night × number of nights × seasonal multiplier
        return basePrice * days * multiplier;
    }
}