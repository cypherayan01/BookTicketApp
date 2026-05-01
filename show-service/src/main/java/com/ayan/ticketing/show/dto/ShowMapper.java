package com.ayan.ticketing.show.dto;

import com.ayan.ticketing.show.entity.Show;
import com.ayan.ticketing.show.entity.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ShowMapper {

    ShowResponse toShowResponse(Show show);

    VenueResponse toVenueResponse(Venue venue);
}
