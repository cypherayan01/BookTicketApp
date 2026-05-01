package com.ayan.ticketing.show.service;

import com.ayan.ticketing.common.exceptions.ResourceNotFoundException;
import com.ayan.ticketing.show.dto.CreateShowRequest;
import com.ayan.ticketing.show.dto.ShowMapper;
import com.ayan.ticketing.show.dto.ShowResponse;
import com.ayan.ticketing.show.entity.Show;
import com.ayan.ticketing.show.entity.Venue;
import com.ayan.ticketing.show.repository.ShowRepository;
import com.ayan.ticketing.show.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final VenueRepository venueRepository;
    private final ShowMapper showMapper;

    @Transactional
    public ShowResponse createShow(CreateShowRequest request) {
        Venue venue = venueRepository.findById(request.getVenueId())
            .orElseThrow(() -> new ResourceNotFoundException("Venue", request.getVenueId()));

        Show show = Show.builder()
            .title(request.getTitle())
            .description(request.getDescription())
            .genre(request.getGenre())
            .language(request.getLanguage())
            .durationMinutes(request.getDurationMinutes())
            .startTime(request.getStartTime())
            .basePrice(request.getBasePrice())
            .venue(venue)
            .build();

        Show saved = showRepository.save(show);
        return showMapper.toShowResponse(saved);
    }

    @Transactional(readOnly = true)
    public ShowResponse getShow(Long id) {
        Show show = showRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Show", id));
        return showMapper.toShowResponse(show);
    }

    @Transactional(readOnly = true)
    public Page<ShowResponse> listShows(String city, Pageable pageable) {
        Page<Show> shows = (city != null && !city.isBlank())
            ? showRepository.findByVenue_City(city, pageable)
            : showRepository.findAll(pageable);
        return shows.map(showMapper::toShowResponse);
    }
}
