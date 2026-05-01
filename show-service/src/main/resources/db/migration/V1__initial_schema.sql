-- V1: Initial schema for show-service
-- Creates venues and shows tables

CREATE TABLE IF NOT EXISTS venues (
    id              BIGSERIAL PRIMARY KEY,
    name            VARCHAR(150) NOT NULL,
    city            VARCHAR(100) NOT NULL,
    address         VARCHAR(500),
    total_capacity  INTEGER NOT NULL CHECK (total_capacity > 0),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at      TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_venues_city ON venues (city);

CREATE TABLE IF NOT EXISTS shows (
    id                BIGSERIAL PRIMARY KEY,
    title             VARCHAR(200) NOT NULL,
    description       TEXT,
    genre             VARCHAR(50) NOT NULL,
    language          VARCHAR(20) NOT NULL,
    duration_minutes  INTEGER NOT NULL CHECK (duration_minutes > 0),
    start_time        TIMESTAMP WITH TIME ZONE NOT NULL,
    base_price        NUMERIC(10, 2) NOT NULL CHECK (base_price >= 0),
    venue_id          BIGINT NOT NULL REFERENCES venues(id),
    status            VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
    created_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at        TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_shows_start_time ON shows (start_time);
CREATE INDEX idx_shows_venue ON shows (venue_id);
CREATE INDEX idx_shows_status ON shows (status);
