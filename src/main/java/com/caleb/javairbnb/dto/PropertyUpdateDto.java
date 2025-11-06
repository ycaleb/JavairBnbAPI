package com.caleb.javairbnb.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
public class PropertyUpdateDto {
    private String title;
    private String description;
    private String address;
    private BigDecimal pricePerNight;
}
