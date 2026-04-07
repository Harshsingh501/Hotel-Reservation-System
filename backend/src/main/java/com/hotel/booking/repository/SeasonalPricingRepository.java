//package com.hotel.booking.repository;
//
//import com.hotel.booking.model.SeasonalPricing;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.time.LocalDate;
//import java.util.List;
//
//public interface SeasonalPricingRepository extends JpaRepository<SeasonalPricing, Long> {
//
//    List<SeasonalPricing> findByRoomType(String roomType);
//}
package com.hotel.booking.repository;

import com.hotel.booking.model.SeasonalPricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface SeasonalPricingRepository extends JpaRepository<SeasonalPricing, Long> {

    // Original method (kept for other uses)
    List<SeasonalPricing> findByRoomType(String roomType);

    /**
     * Finds seasonal pricing records whose date range overlaps with the booking dates.
     *
     * Overlap condition: season.startDate <= checkOut AND season.endDate >= checkIn
     * This correctly handles all overlap cases (partial, full, contained).
     */
    @Query("SELECT s FROM SeasonalPricing s " +
            "WHERE s.roomType = :roomType " +
            "AND s.startDate <= :checkOut " +
            "AND s.endDate >= :checkIn")
    List<SeasonalPricing> findOverlappingSeasons(
            @Param("roomType") String roomType,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );
}