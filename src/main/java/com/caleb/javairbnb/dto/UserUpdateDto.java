package com.caleb.javairbnb.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDto {
    private String name;
    @Email private String email;
    private String phone;
    private Integer age;
}


