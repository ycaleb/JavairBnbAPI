package com.caleb.javairbnb.dto;

import com.caleb.javairbnb.domain.User;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPublicDto {
    private UUID id;
    private String name;
    private String email;
    private String cpf;
    private Integer age;
    private String phone;
    private Boolean deleted;

    public static UserPublicDto fromEntity(User u) {
        return new UserPublicDto(u.getId(), u.getName(), u.getEmail(), u.getCpf(), u.getAge(), u.getPhone(), u.getDeleted());
    }
}



