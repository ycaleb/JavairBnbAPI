package com.caleb.javairbnb.service;

import com.caleb.javairbnb.domain.Property;
import com.caleb.javairbnb.dto.PropertyCreateDto;
import com.caleb.javairbnb.dto.PropertyUpdateDto;
import com.caleb.javairbnb.repository.PropertyRepository;
import com.caleb.javairbnb.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public PropertyService(PropertyRepository propertyRepository, UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public Property create(PropertyCreateDto dto) {
        var owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner user not found"));

        Property p = Property.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .address(dto.getAddress())
                .pricePerNight(dto.getPricePerNight())
                .owner(owner)
                .deleted(false)
                .build();

        return propertyRepository.save(p);
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public Property getById(UUID propertyId) {
        return propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));
    }

    public List<Property> findByOwnerId(UUID ownerId) {
        return propertyRepository.findAll().stream()
                .filter(p -> p.getOwner().getId().equals(ownerId))
                .toList();
    }

    public Property update(UUID propertyId, PropertyUpdateDto dto) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));

        if (dto.getTitle() != null) property.setTitle(dto.getTitle());
        if (dto.getDescription() != null) property.setDescription(dto.getDescription());
        if (dto.getAddress() != null) property.setAddress(dto.getAddress());
        if (dto.getPricePerNight() != null) property.setPricePerNight(dto.getPricePerNight());

        return propertyRepository.save(property);
    }

    public void delete(UUID propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));
        property.setDeleted(true);
        propertyRepository.save(property);
    }
}
