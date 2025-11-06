package com.caleb.javairbnb.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingCreateDto {
    @NotNull private UUID propertyId;
    @NotNull private UUID userId;
    @NotNull private LocalDate startDate;
    @NotNull private LocalDate endDate;
}
