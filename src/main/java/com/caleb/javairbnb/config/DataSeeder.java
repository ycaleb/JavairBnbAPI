package com.caleb.javairbnb.config;

import com.caleb.javairbnb.domain.*;
import com.caleb.javairbnb.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(
            UserRepository userRepo,
            PropertyRepository propertyRepo,
            BookingRepository bookingRepo,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            if (userRepo.count() == 0) {
                // --- Admin User ---
                User admin1 = User.builder()
                        .name("Admin1")
                        .email("admin1@javairbnb.com")
                        .cpf("12345678910")
                        .age(30)
                        .phone("+5511999999999")
                        .deleted(false)
                        .passwordHash(passwordEncoder.encode("admin123!"))
                        .build();
                User admin2 = User.builder()
                        .name("Admin2")
                        .email("admin2@javairbnb.com")
                        .cpf("10987654321")
                        .age(30)
                        .phone("+5511888888888")
                        .deleted(false)
                        .passwordHash(passwordEncoder.encode("admin123!"))
                        .build();

                userRepo.saveAll(List.of(admin1, admin2));

                // --- Properties ---
                Property p1 = Property.builder()
                        .title("Central Apartment")
                        .description("Apartment in the city center, close to everything")
                        .address("Rua Principal, 123")
                        .pricePerNight(new BigDecimal("150.00"))
                        .owner(admin2)
                        .deleted(false)
                        .build();

                Property p2 = Property.builder()
                        .title("Beach House")
                        .description("Beautiful house by the beach, 3 bedrooms")
                        .address("Av. Beira Mar, 456")
                        .pricePerNight(new BigDecimal("350.00"))
                        .owner(admin2)
                        .deleted(false)
                        .build();

                Property p3 = Property.builder()
                        .title("Modern Penthouse")
                        .description("Penthouse with panoramic view")
                        .address("Av. das Nacoes, 789")
                        .pricePerNight(new BigDecimal("500.00"))
                        .owner(admin2)
                        .deleted(false)
                        .build();

                Property p4 = Property.builder()
                        .title("Mountain Chalet")
                        .description("Cozy chalet in the mountains")
                        .address("Estrada da Serra, 321")
                        .pricePerNight(new BigDecimal("220.00"))
                        .owner(admin2)
                        .deleted(false)
                        .build();

                propertyRepo.saveAll(List.of(p1, p2, p3, p4));

                // --- Bookings ---
                Booking b1 = Booking.builder()
                        .property(p1)
                        .user(admin1)
                        .startDate(LocalDate.now().plusDays(1))
                        .endDate(LocalDate.now().plusDays(3))
                        .totalPrice(p1.getPricePerNight().multiply(new BigDecimal(2)))
                        .status(BookingStatus.CONFIRMED)
                        .cancelled(false)
                        .build();

                Booking b2 = Booking.builder()
                        .property(p2)
                        .user(admin1)
                        .startDate(LocalDate.now().plusDays(5))
                        .endDate(LocalDate.now().plusDays(8))
                        .totalPrice(p2.getPricePerNight().multiply(new BigDecimal(3)))
                        .status(BookingStatus.CONFIRMED)
                        .cancelled(true)
                        .build();

                Booking b3 = Booking.builder()
                        .property(p3)
                        .user(admin2)
                        .startDate(LocalDate.now().plusDays(2))
                        .endDate(LocalDate.now().plusDays(4))
                        .totalPrice(p3.getPricePerNight().multiply(new BigDecimal(2)))
                        .status(BookingStatus.CONFIRMED)
                        .cancelled(true)
                        .build();

                Booking b4 = Booking.builder()
                        .property(p4)
                        .user(admin2)
                        .startDate(LocalDate.now().plusDays(7))
                        .endDate(LocalDate.now().plusDays(10))
                        .totalPrice(p4.getPricePerNight().multiply(new BigDecimal(3)))
                        .status(BookingStatus.CONFIRMED)
                        .cancelled(false)
                        .build();

                bookingRepo.saveAll(List.of(b1, b2, b3, b4));
            }
        };
    }
}
