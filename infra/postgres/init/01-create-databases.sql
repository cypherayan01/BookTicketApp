-- Creates one database per microservice (database-per-service pattern)
-- Runs automatically on first container start.

CREATE DATABASE show_db;
CREATE DATABASE booking_db;
CREATE DATABASE payment_db;
CREATE DATABASE notification_db;
