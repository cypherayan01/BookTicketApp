package com.ayan.ticketing.show.dto;

import com.ayan.ticketing.show.entity.Show;
import com.ayan.ticketing.show.entity.Venue;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-01T15:23:30+0530",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.10.2.jar, environment: Java 21.0.8 (Homebrew)"
)
@Component
public class ShowMapperImpl implements ShowMapper {

    @Override
    public ShowResponse toShowResponse(Show show) {
        if ( show == null ) {
            return null;
        }

        ShowResponse.ShowResponseBuilder showResponse = ShowResponse.builder();

        showResponse.id( show.getId() );
        showResponse.title( show.getTitle() );
        showResponse.description( show.getDescription() );
        showResponse.genre( show.getGenre() );
        showResponse.language( show.getLanguage() );
        showResponse.durationMinutes( show.getDurationMinutes() );
        showResponse.startTime( show.getStartTime() );
        showResponse.basePrice( show.getBasePrice() );
        showResponse.status( show.getStatus() );
        showResponse.venue( toVenueResponse( show.getVenue() ) );

        return showResponse.build();
    }

    @Override
    public VenueResponse toVenueResponse(Venue venue) {
        if ( venue == null ) {
            return null;
        }

        VenueResponse.VenueResponseBuilder venueResponse = VenueResponse.builder();

        venueResponse.id( venue.getId() );
        venueResponse.name( venue.getName() );
        venueResponse.city( venue.getCity() );
        venueResponse.address( venue.getAddress() );
        venueResponse.totalCapacity( venue.getTotalCapacity() );

        return venueResponse.build();
    }
}
