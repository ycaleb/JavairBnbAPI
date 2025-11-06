package com.caleb.javairbnb.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyCreateDto {
    @NotBlank private String title;
    private String description;
    @NotBlank private String address;
    @NotNull @DecimalMin("0.01") private BigDecimal pricePerNight;
    @NotNull private java.util.UUID ownerId;
}
