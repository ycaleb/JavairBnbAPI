package com.caleb.javairbnb.service;

import com.caleb.javairbnb.domain.User;
import com.caleb.javairbnb.dto.UserCreateDto;
import com.caleb.javairbnb.dto.UserPublicDto;
import com.caleb.javairbnb.dto.UserUpdateDto;
import com.caleb.javairbnb.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.encoder = new BCryptPasswordEncoder();
    }

    public User create(UserCreateDto dto) {
        if (userRepository.existsByCpf(dto.getCpf())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF already registered");
        }

        User u = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .cpf(dto.getCpf())
                .age(dto.getAge())
                .phone(dto.getPhone())
                .passwordHash(encoder.encode(dto.getPassword()))
                .build();
        return userRepository.save(u);
    }

    public UserPublicDto getUserById(UUID id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return UserPublicDto.fromEntity(u);
    }

    public List<UserPublicDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserPublicDto::fromEntity)
                .toList();
    }

    public UserPublicDto updateUser(UUID id, UserUpdateDto dto) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (dto.getName() != null) u.setName(dto.getName());
        if (dto.getEmail() != null) u.setEmail(dto.getEmail());
        if (dto.getPhone() != null) u.setPhone(dto.getPhone());
        if (dto.getAge() != null) u.setAge(dto.getAge());
        return UserPublicDto.fromEntity(userRepository.save(u));
    }

    public void softDeleteUser(UUID id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        u.setDeleted(true);
        userRepository.save(u);
    }
}

