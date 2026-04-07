package com.hotel.booking.config;

import com.hotel.booking.model.Room;
import com.hotel.booking.model.SeasonalPricing;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.SeasonalPricingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

/**
 * NEW FILE — Seeds the database with sample rooms and seasonal pricing on startup.
 * Without this, the seasonal_pricing table is always empty and pricing never activates.
 *
 * Safe to run multiple times — checks if data already exists before inserting.
 */
@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(RoomRepository roomRepository,
                                      SeasonalPricingRepository seasonalPricingRepository) {
        return args -> {

            // ── Seed Rooms (only if table is empty) ──────────────────────────
            if (roomRepository.count() == 0) {
                roomRepository.save(new Room("101", "STANDARD", 2000.0, true));
                roomRepository.save(new Room("102", "STANDARD", 2000.0, true));
                roomRepository.save(new Room("201", "DELUXE",   3500.0, true));
                roomRepository.save(new Room("202", "DELUXE",   3500.0, true));
                roomRepository.save(new Room("301", "SUITE",    6000.0, true));
                System.out.println("✅ Rooms seeded.");
            }

            // ── Seed Seasonal Pricing (only if table is empty) ───────────────
            if (seasonalPricingRepository.count() == 0) {

                // PEAK season for DELUXE rooms (Dec 20 – Jan 5)
                SeasonalPricing peakDeluxe = new SeasonalPricing();
                peakDeluxe.setSeasonName("PEAK");
                peakDeluxe.setRoomType("DELUXE");
                peakDeluxe.setStartDate(LocalDate.of(2025, 12, 20));
                peakDeluxe.setEndDate(LocalDate.of(2026, 1, 5));
                peakDeluxe.setMultiplier(1.5);
                seasonalPricingRepository.save(peakDeluxe);

                // PEAK season for SUITE rooms (Dec 20 – Jan 5)
                SeasonalPricing peakSuite = new SeasonalPricing();
                peakSuite.setSeasonName("PEAK");
                peakSuite.setRoomType("SUITE");
                peakSuite.setStartDate(LocalDate.of(2025, 12, 20));
                peakSuite.setEndDate(LocalDate.of(2026, 1, 5));
                peakSuite.setMultiplier(1.5);
                seasonalPricingRepository.save(peakSuite);

                // PEAK season for STANDARD rooms (Dec 20 – Jan 5)
                SeasonalPricing peakStandard = new SeasonalPricing();
                peakStandard.setSeasonName("PEAK");
                peakStandard.setRoomType("STANDARD");
                peakStandard.setStartDate(LocalDate.of(2025, 12, 20));
                peakStandard.setEndDate(LocalDate.of(2026, 1, 5));
                peakStandard.setMultiplier(1.3);
                seasonalPricingRepository.save(peakStandard);

                // OFF_SEASON for DELUXE rooms (Feb – Mar)
                SeasonalPricing offDeluxe = new SeasonalPricing();
                offDeluxe.setSeasonName("OFF_SEASON");
                offDeluxe.setRoomType("DELUXE");
                offDeluxe.setStartDate(LocalDate.of(2026, 2, 1));
                offDeluxe.setEndDate(LocalDate.of(2026, 3, 31));
                offDeluxe.setMultiplier(0.8);
                seasonalPricingRepository.save(offDeluxe);

                System.out.println("✅ Seasonal pricing seeded.");
            }
        };
    }
}