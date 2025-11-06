package com.caleb.javairbnb.controller;

import com.caleb.javairbnb.domain.User;
import com.caleb.javairbnb.dto.UserCreateDto;
import com.caleb.javairbnb.dto.UserPublicDto;
import com.caleb.javairbnb.dto.UserUpdateDto;
import com.caleb.javairbnb.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService svc;

    public UserController(UserService svc) { this.svc = svc; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody UserCreateDto dto) {
        return svc.create(dto);
    }

    @GetMapping
    public List<UserPublicDto> getAll() {
        return svc.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserPublicDto getById(@PathVariable UUID id) {
        return svc.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserPublicDto update(@PathVariable UUID id, @RequestBody UserUpdateDto dto) {
        return svc.updateUser(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        svc.softDeleteUser(id);
    }
}

