package com.ayan.ticketing.show.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CreateShowRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 200)
    private String title;

    @Size(max = 2000)
    private String description;

    @NotBlank
    @Size(max = 50)
    private String genre;

    @NotBlank
    @Size(max = 20)
    private String language;

    @NotNull
    @Min(value = 1, message = "Duration must be at least 1 minute")
    private Integer durationMinutes;

    @NotNull
    @Future(message = "Start time must be in the future")
    private Instant startTime;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Base price must be positive")
    private BigDecimal basePrice;

    @NotNull
    private Long venueId;
}
