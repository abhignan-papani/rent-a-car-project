package com.desi.rentacar.controller;

import com.desi.rentacar.model.BookingStatus;
import com.desi.rentacar.payload.response.DashboardStatsResponse;
import com.desi.rentacar.repository.BookingRepository;
import com.desi.rentacar.repository.CarRepository;
import com.desi.rentacar.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/stats")
    public ResponseEntity<?> getDashboardStats() {
        long totalCars = carRepository.count();
        long availableCars = carRepository.findByAvailabilityTrue().size();
        long activeBookings = bookingRepository.findByStatus(BookingStatus.BOOKED).size();
        long totalUsers = userRepository.count();

        DashboardStatsResponse stats = new DashboardStatsResponse(
                totalCars,
                availableCars,
                activeBookings,
                totalUsers
        );

        return ResponseEntity.ok(stats);
    }
}
