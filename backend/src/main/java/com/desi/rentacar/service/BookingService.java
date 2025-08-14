package com.desi.rentacar.service;

import com.desi.rentacar.model.Booking;
import com.desi.rentacar.model.BookingStatus;
import com.desi.rentacar.model.Car;
import com.desi.rentacar.model.User;
import com.desi.rentacar.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private CarService carService;
    
    @Autowired
    private UserService userService;
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByUser(User user) {
        return bookingRepository.findByUser(user);
    }
    
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
    
    public List<Booking> getBookingsByUserAndStatus(User user, BookingStatus status) {
        return bookingRepository.findByUserAndStatus(user, status);
    }
    
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found with id: " + id));
    }
    
    @Transactional
    public Booking createBooking(Long userId, Long carId, LocalDate startDate, LocalDate endDate) {
        User user = userService.getUserById(userId);
        Car car = carService.getCarById(carId);
        
        if (!car.getAvailability()) {
            throw new IllegalStateException("Car is not available for booking");
        }
        
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date cannot be in the past");
        }
        
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        
        // Calculate total price
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1; // +1 to include the end date
        BigDecimal totalPrice = car.getPricePerDay().multiply(BigDecimal.valueOf(days));
        
        // Create booking
        Booking booking = new Booking(user, car, startDate, endDate, totalPrice);
        
        // Update car availability
        car.setAvailability(false);
        carService.updateCar(car.getId(), car);
        
        return bookingRepository.save(booking);
    }
    
    @Transactional
    public Booking updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = getBookingById(id);
        booking.setStatus(status);
        
        // If booking is cancelled or returned, make the car available again
        if (status == BookingStatus.CANCELLED || status == BookingStatus.RETURNED) {
            Car car = booking.getCar();
            car.setAvailability(true);
            carService.updateCar(car.getId(), car);
        }
        
        return bookingRepository.save(booking);
    }
    
    @Transactional
    public Booking extendBooking(Long id, LocalDate newEndDate) {
        Booking booking = getBookingById(id);
        
        if (booking.getStatus() != BookingStatus.BOOKED) {
            throw new IllegalStateException("Cannot extend a booking that is not in 'booked' status");
        }
        
        if (newEndDate.isBefore(booking.getEndDate())) {
            throw new IllegalArgumentException("New end date must be after current end date");
        }
        
        // Calculate additional days and price
        long additionalDays = ChronoUnit.DAYS.between(booking.getEndDate(), newEndDate);
        BigDecimal additionalPrice = booking.getCar().getPricePerDay().multiply(BigDecimal.valueOf(additionalDays));
        
        // Update booking
        booking.setEndDate(newEndDate);
        booking.setTotalPrice(booking.getTotalPrice().add(additionalPrice));
        
        return bookingRepository.save(booking);
    }
    
    public void deleteBooking(Long id) {
        Booking booking = getBookingById(id);
        
        // Make car available again if booking was active
        if (booking.getStatus() == BookingStatus.BOOKED) {
            Car car = booking.getCar();
            car.setAvailability(true);
            carService.updateCar(car.getId(), car);
        }
        
        bookingRepository.delete(booking);
    }
}
