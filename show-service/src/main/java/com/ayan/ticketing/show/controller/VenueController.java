package com.ayan.ticketing.show.controller;

import com.ayan.ticketing.show.dto.CreateVenueRequest;
import com.ayan.ticketing.show.dto.VenueResponse;
import com.ayan.ticketing.show.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
@Tag(name = "Venues", description = "Venue management endpoints")
public class VenueController {

    private final VenueService venueService;

    @PostMapping
    @Operation(summary = "Create a new venue")
    public ResponseEntity<VenueResponse> createVenue(@Valid @RequestBody CreateVenueRequest request) {
        VenueResponse created = venueService.createVenue(request);
        return ResponseEntity.created(URI.create("/api/v1/venues/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get venue by id")
    public VenueResponse getVenue(@PathVariable Long id) {
        return venueService.getVenue(id);
    }

    @GetMapping
    @Operation(summary = "List venues with optional city filter")
    public List<VenueResponse> listVenues(@RequestParam(required = false) String city) {
        return venueService.listVenues(city);
    }
}
