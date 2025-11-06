package com.caleb.javairbnb.controller;

import com.caleb.javairbnb.domain.Booking;
import com.caleb.javairbnb.dto.BookingCreateDto;
import com.caleb.javairbnb.dto.BookingUpdateDto;
import com.caleb.javairbnb.repository.BookingRepository;
import com.caleb.javairbnb.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService svc;
    private final BookingRepository repo;

    public BookingController(BookingService svc, BookingRepository repo) {
        this.svc = svc;
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking create(@Valid @RequestBody BookingCreateDto dto, Authentication auth) {
        String userId = (String) auth.getPrincipal();
        dto.setUserId(UUID.fromString(userId));
        return svc.createBooking(dto);
    }

    @GetMapping("/property/{propertyId}")
    public List<Booking> bookingsByProperty(@PathVariable UUID propertyId) {
        return repo.findAll().stream()
                .filter(b -> b.getProperty().getId().equals(propertyId))
                .toList();
    }

    @GetMapping("/me")
    public List<Booking> myBookings(Authentication auth) {
        String userId = (String) auth.getPrincipal();
        UUID uuid = UUID.fromString(userId);
        return repo.findAll().stream()
                .filter(b -> b.getUser().getId().equals(uuid))
                .toList();
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable UUID id, @RequestBody BookingUpdateDto dto, Authentication auth) {
        String userId = (String) auth.getPrincipal();
        Booking b = svc.updateBooking(id, dto);

        if (!b.getUser().getId().toString().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot edit another user's booking");
        }
        return b;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable UUID id, Authentication auth) {
        String userId = (String) auth.getPrincipal();
        Booking b = svc.getBookingById(id);

        if (!b.getUser().getId().toString().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot cancel another user's booking");
        }

        svc.cancelBooking(id);
    }


}
