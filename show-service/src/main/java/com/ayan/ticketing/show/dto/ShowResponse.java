package com.ayan.ticketing.show.dto;

import com.ayan.ticketing.show.entity.ShowStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
public class ShowResponse {
    private Long id;
    private String title;
    private String description;
    private String genre;
    private String language;
    private Integer durationMinutes;
    private Instant startTime;
    private BigDecimal basePrice;
    private ShowStatus status;
    private VenueResponse venue;
}
