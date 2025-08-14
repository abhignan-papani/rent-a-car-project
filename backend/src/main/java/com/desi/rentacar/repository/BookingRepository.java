package com.desi.rentacar.repository;

import com.desi.rentacar.model.Booking;
import com.desi.rentacar.model.BookingStatus;
import com.desi.rentacar.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByStatus(BookingStatus status);
    List<Booking> findByUserAndStatus(User user, BookingStatus status);
}
