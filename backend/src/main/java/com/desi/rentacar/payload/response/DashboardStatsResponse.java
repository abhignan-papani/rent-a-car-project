package com.desi.rentacar.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStatsResponse {
    private long totalCars;
    private long availableCars;
    private long activeBookings;
    private long totalUsers;
}
