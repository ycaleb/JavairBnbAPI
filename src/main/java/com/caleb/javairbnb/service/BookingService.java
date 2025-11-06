package com.caleb.javairbnb.service;

import com.caleb.javairbnb.domain.*;
import com.caleb.javairbnb.dto.BookingCreateDto;
import com.caleb.javairbnb.dto.BookingUpdateDto;
import com.caleb.javairbnb.repository.BookingRepository;
import com.caleb.javairbnb.repository.PropertyRepository;
import com.caleb.javairbnb.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          PropertyRepository propertyRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public Booking createBooking(BookingCreateDto dto) {
        if (dto.getEndDate().isBefore(dto.getStartDate()) || dto.getEndDate().isEqual(dto.getStartDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "endDate must be after startDate");
        }

        var property = propertyRepository.findById(dto.getPropertyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));

        var user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        var overlaps = bookingRepository.findOverlappingBookings(property.getId(), dto.getStartDate(), dto.getEndDate(), BookingStatus.CONFIRMED);
        if (!overlaps.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Property is already booked for this period");
        }

        long nights = ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate());
        if (nights <= 0) nights = 1;

        BigDecimal total = property.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        Booking booking = Booking.builder()
                .property(property)
                .user(user)
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .totalPrice(total)
                .status(BookingStatus.CONFIRMED)
                .build();

        return bookingRepository.save(booking);
    }

    public Booking updateBooking(UUID bookingId, BookingUpdateDto dto) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));

        if (dto.getEndDate().isBefore(dto.getStartDate()) || dto.getEndDate().isEqual(dto.getStartDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "endDate must be after startDate");
        }

        long nights = ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate());
        if (nights <= 0) nights = 1;

        booking.setStartDate(dto.getStartDate());
        booking.setEndDate(dto.getEndDate());
        booking.setTotalPrice(booking.getProperty().getPricePerNight().multiply(BigDecimal.valueOf(nights)));
        booking.setCancelled(dto.isCancelled());

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
        booking.setCancelled(true);
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(UUID id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
    }


}
