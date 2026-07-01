package com.example.hotel.service;

import com.example.hotel.exception.InvalidBookingException;
import com.example.hotel.exception.ResourceNotFoundException;
import com.example.hotel.model.Booking;
import com.example.hotel.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
        if (booking.getCheckInDate().isBefore(LocalDate.now())) {
            throw new InvalidBookingException("Check-in date cannot be in the past");
        }

        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new InvalidBookingException("Check-out date must be after check-in date");
        }

        long days = ChronoUnit.DAYS.between(booking.getCheckInDate(), booking.getCheckOutDate());
        if (days < 1) {
            throw new InvalidBookingException("Minimum booking duration is 1 night");
        }

        booking.setStatus("PENDING");
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking confirmBooking(Long id) {
        Booking booking = getBookingById(id);
        if (!"PENDING".equals(booking.getStatus())) {
            throw new InvalidBookingException("Only pending bookings can be confirmed");
        }
        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long id) {
        Booking booking = getBookingById(id);

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new InvalidBookingException("Booking is already cancelled");
        }

        LocalDate now = LocalDate.now();
        long hoursUntilCheckIn = ChronoUnit.HOURS.between(now.atStartOfDay(), booking.getCheckInDate().atStartOfDay());

        if (hoursUntilCheckIn < 24) {
            throw new InvalidBookingException("Cannot cancel booking within 24 hours of check-in");
        }

        booking.setStatus("CANCELLED");
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    public List<Booking> getBookingsByRoomId(Long roomId) {
        return bookingRepository.findByRoomId(roomId);
    }

    public void deleteBooking(Long id) {
        Booking booking = getBookingById(id);
        bookingRepository.delete(booking);
    }
}
