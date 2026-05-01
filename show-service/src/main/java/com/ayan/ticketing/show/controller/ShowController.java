package com.ayan.ticketing.show.controller;

import com.ayan.ticketing.show.dto.CreateShowRequest;
import com.ayan.ticketing.show.dto.ShowResponse;
import com.ayan.ticketing.show.service.ShowService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/v1/shows")
@RequiredArgsConstructor
@Tag(name = "Shows", description = "Show management endpoints")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping
    @Operation(summary = "Create a new show")
    public ResponseEntity<ShowResponse> createShow(@Valid @RequestBody CreateShowRequest request) {
        ShowResponse created = showService.createShow(request);
        return ResponseEntity.created(URI.create("/api/v1/shows/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get show by id")
    public ShowResponse getShow(@PathVariable Long id) {
        return showService.getShow(id);
    }

    @GetMapping
    @Operation(summary = "List shows with optional city filter and pagination")
    public Page<ShowResponse> listShows(
        @RequestParam(required = false) String city,
        Pageable pageable
    ) {
        return showService.listShows(city, pageable);
    }
}
