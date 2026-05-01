package com.ayan.ticketing.show.service;

import com.ayan.ticketing.common.exceptions.ResourceNotFoundException;
import com.ayan.ticketing.show.dto.CreateVenueRequest;
import com.ayan.ticketing.show.dto.ShowMapper;
import com.ayan.ticketing.show.dto.VenueResponse;
import com.ayan.ticketing.show.entity.Venue;
import com.ayan.ticketing.show.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;
    private final ShowMapper showMapper;

    @Transactional
    public VenueResponse createVenue(CreateVenueRequest request) {
        Venue venue = Venue.builder()
            .name(request.getName())
            .city(request.getCity())
            .address(request.getAddress())
            .totalCapacity(request.getTotalCapacity())
            .build();
        return showMapper.toVenueResponse(venueRepository.save(venue));
    }

    @Transactional(readOnly = true)
    public VenueResponse getVenue(Long id) {
        return venueRepository.findById(id)
            .map(showMapper::toVenueResponse)
            .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
    }

    @Transactional(readOnly = true)
    public List<VenueResponse> listVenues(String city) {
        List<Venue> venues = (city != null && !city.isBlank())
            ? venueRepository.findByCity(city)
            : venueRepository.findAll();
        return venues.stream().map(showMapper::toVenueResponse).toList();
    }
}
