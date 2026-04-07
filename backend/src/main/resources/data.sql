-- =========================
-- INSERT ROOMS
-- =========================

INSERT INTO room (room_number, room_type, price, available)
VALUES ('101', 'DELUXE', 2000, true);

INSERT INTO room (room_number, room_type, price, available)
VALUES ('102', 'STANDARD', 1500, true);

INSERT INTO room (room_number, room_type, price, available)
VALUES ('103', 'DELUXE', 2500, true);


-- =========================
-- INSERT SEASONAL PRICING
-- =========================

INSERT INTO seasonal_pricing (season_name, start_date, end_date, multiplier, room_type)
VALUES ('PEAK', '2026-04-01', '2026-04-30', 1.5, 'DELUXE');

INSERT INTO seasonal_pricing (season_name, start_date, end_date, multiplier, room_type)
VALUES ('OFF_SEASON', '2026-05-01', '2026-05-31', 0.8, 'DELUXE');

INSERT INTO seasonal_pricing (season_name, start_date, end_date, multiplier, room_type)
VALUES ('PEAK', '2026-04-01', '2026-04-30', 1.3, 'STANDARD');

INSERT INTO seasonal_pricing (season_name, start_date, end_date, multiplier, room_type)
VALUES ('OFF_SEASON', '2026-05-01', '2026-05-31', 0.9, 'STANDARD');