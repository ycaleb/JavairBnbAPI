package com.caleb.javairbnb.repository;

import com.caleb.javairbnb.domain.Booking;
import com.caleb.javairbnb.domain.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    @Query("""
        SELECT b FROM Booking b
        WHERE b.property.id = :propertyId
          AND b.status = :status
          AND b.startDate <= :endDate
          AND b.endDate >= :startDate
        """)
    List<Booking> findOverlappingBookings(
            @Param("propertyId") UUID propertyId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("status") BookingStatus status
    );
}
