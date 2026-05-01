-- V2: Seed sample data for local development

INSERT INTO venues (name, city, address, total_capacity, created_at, updated_at) VALUES
    ('PVR Cinemas Phoenix', 'Mumbai', 'Phoenix Mall, Lower Parel', 250, NOW(), NOW()),
    ('INOX City Centre', 'Siliguri', 'City Centre Mall, Sevoke Road', 180, NOW(), NOW()),
    ('Cinepolis Forum', 'Bangalore', 'Forum Mall, Koramangala', 220, NOW(), NOW());

INSERT INTO shows (title, description, genre, language, duration_minutes, start_time, base_price, venue_id, status, created_at, updated_at) VALUES
    ('Inception', 'A thief who steals corporate secrets through dream-sharing technology', 'Sci-Fi', 'English', 148, NOW() + INTERVAL '2 days', 350.00, 1, 'SCHEDULED', NOW(), NOW()),
    ('RRR', 'A fictional story about two real-life Indian revolutionaries', 'Action', 'Hindi', 187, NOW() + INTERVAL '3 days', 280.00, 2, 'SCHEDULED', NOW(), NOW()),
    ('Dune Part Two', 'Paul Atreides unites with Chani and the Fremen', 'Sci-Fi', 'English', 166, NOW() + INTERVAL '5 days', 400.00, 3, 'SCHEDULED', NOW(), NOW());
