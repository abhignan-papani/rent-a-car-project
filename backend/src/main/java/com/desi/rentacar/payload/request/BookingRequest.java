package com.desi.rentacar.payload.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class BookingRequest {
    @NotNull
    private Long carId;
    
    @NotBlank
    private String startDate;
    
    @NotBlank
    private String endDate;
}
