package com.caleb.javairbnb.controller;

import com.caleb.javairbnb.domain.Property;
import com.caleb.javairbnb.dto.PropertyCreateDto;
import com.caleb.javairbnb.dto.PropertyUpdateDto;
import com.caleb.javairbnb.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService svc;

    public PropertyController(PropertyService svc) {
        this.svc = svc;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Property create(@Valid @RequestBody PropertyCreateDto dto, Authentication auth) {
        dto.setOwnerId(UUID.fromString((String) auth.getPrincipal()));
        return svc.create(dto);
    }

    @GetMapping
    public List<Property> list() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public Property get(@PathVariable UUID id) {
        return svc.getById(id);
    }

    @GetMapping("/mine")
    public List<Property> myProperties(Authentication auth) {
        UUID userId = UUID.fromString((String) auth.getPrincipal());
        return svc.findByOwnerId(userId);
    }

    @PutMapping("/{id}")
    public Property update(@PathVariable UUID id, @RequestBody PropertyUpdateDto dto) {
        return svc.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        svc.delete(id);
    }
}
