package com.ayan.ticketing.show.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateVenueRequest {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotBlank
    @Size(max = 100)
    private String city;

    @Size(max = 500)
    private String address;

    @NotNull
    @Min(value = 1)
    private Integer totalCapacity;
}
