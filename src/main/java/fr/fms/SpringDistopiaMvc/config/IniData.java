package fr.fms.SpringDistopiaMvc.config;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import fr.fms.SpringDistopiaMvc.dao.*;
import fr.fms.SpringDistopiaMvc.entities.*;

@Configuration
public class IniData {

    @Bean
    public CommandLineRunner initDatabase(
            CityRepository cityRepository,
            AddressRepository addressRepository,
            CinemaRepository cinemaRepository,
            MovieRepository movieRepository,
            ScreeningRepository screeningRepository,
            UserRepository userRepository,
            BookingRepitory bookingRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Éviter de recréer les données à chaque démarrage
            if (cityRepository.count() > 0) {
                return;
            }

            // ==========================
            // VILLES
            // ==========================

            City toulouse = cityRepository.save(
                new City(null, "Toulouse", "31000")
            );

            City bordeaux = cityRepository.save(
                new City(null, "Bordeaux", "33000")
            );

            City paris = cityRepository.save(
                new City(null, "Paris", "75000")
            );

            // ==========================
            // ADRESSES
            // ==========================

            Address address1 = addressRepository.save(
                new Address(null, "10 rue du Capitole", toulouse)
            );

            Address address2 = addressRepository.save(
                new Address(null, "25 rue Alsace Lorraine", toulouse)
            );

            Address address3 = addressRepository.save(
                new Address(null, "15 rue Sainte-Catherine", bordeaux)
            );

            Address address4 = addressRepository.save(
                new Address(null, "20 avenue des Champs-Élysées", paris)
            );

            // ==========================
            // CINÉMAS
            // ==========================

            Cinema cinema1 = cinemaRepository.save(
                new Cinema(null, "Distopia Capitole", address1)
            );

            Cinema cinema2 = cinemaRepository.save(
                new Cinema(null, "Distopia Toulouse Centre", address2)
            );

            Cinema cinema3 = cinemaRepository.save(
                new Cinema(null, "Distopia Bordeaux", address3)
            );

            Cinema cinema4 = cinemaRepository.save(
                new Cinema(null, "Distopia Paris", address4)
            );

            // ==========================
            // FILMS
            // ==========================

            Movie movie1 = movieRepository.save(
                new Movie(null, "Interstellar",
                    "Un voyage à travers l'espace et le temps.", 169)
            );

            Movie movie2 = movieRepository.save(
                new Movie(null, "Inception",
                    "Une exploration du monde des rêves.", 148)
            );

            Movie movie3 = movieRepository.save(
                new Movie(null, "Avatar",
                    "Une aventure sur la planète Pandora.", 162)
            );

            Movie movie4 = movieRepository.save(
                new Movie(null, "Dune",
                    "Une aventure sur la planète Arrakis.", 155)
            );

            // ==========================
            // SÉANCES
            // ==========================

            Screening screening1 = screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(1).withHour(14).withMinute(0),
                    movie1, cinema1)
            );

            Screening screening2 = screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(1).withHour(18).withMinute(0),
                    movie2, cinema1)
            );

            screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(2).withHour(20).withMinute(30),
                    movie1, cinema2)
            );

            screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(2).withHour(16).withMinute(0),
                    movie3, cinema3)
            );

            screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(3).withHour(19).withMinute(0),
                    movie4, cinema4)
            );

            screeningRepository.save(
                new Screening(null,
                    LocalDateTime.now().plusDays(3).withHour(21).withMinute(0),
                    movie2, cinema3)
            );

            // ==========================
            // UTILISATEURS
            // ==========================

            User admin = userRepository.save(
                new User(null,
                    "admin",
                    passwordEncoder.encode("Admin123!"),
                    Role.ADMIN)
            );

            User user = userRepository.save(
                new User(null,
                    "user",
                    passwordEncoder.encode("User123!"),
                    Role.USER)
            );

            // ==========================
            // RÉSERVATIONS
            // ==========================

            bookingRepository.save(
                new Booking(null, user, screening1, 2)
            );

            bookingRepository.save(
                new Booking(null, user, screening2, 1)
            );

            System.out.println("Base de données Distopia initialisée !");
        };
    }
}
