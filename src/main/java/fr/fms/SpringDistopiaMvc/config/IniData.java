package fr.fms.SpringDistopiaMvc.config;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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

            userRepository.findByUsername("admin").ifPresent(admin -> {

                admin.setPassword(
                    passwordEncoder.encode("Admin123!")
                );

                userRepository.save(admin);
            });

            userRepository.findByUsername("user").ifPresent(user -> {

                user.setPassword(
                    passwordEncoder.encode("User123!")
                );

                userRepository.save(user);
            });

            // Éviter de recréer les données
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

            City lyon = cityRepository.save(
                new City(null, "Lyon", "69000")
            );

            City montpellier = cityRepository.save(
                new City(null, "Montpellier", "34000")
            );

            // ==========================
            // ADRESSES
            // ==========================

            List<Address> addresses = addressRepository.saveAll(
                List.of(
                    new Address(null, "10 rue du Capitole", toulouse),
                    new Address(null, "25 rue Alsace Lorraine", toulouse),
                    new Address(null, "15 rue Sainte-Catherine", bordeaux),
                    new Address(null, "20 quai des Chartrons", bordeaux),
                    new Address(null, "20 avenue des Champs-Élysées", paris),
                    new Address(null, "15 rue de Rivoli", paris),
                    new Address(null, "10 place Bellecour", lyon),
                    new Address(null, "25 cours Charlemagne", lyon),
                    new Address(null, "12 place de la Comédie", montpellier),
                    new Address(null, "8 avenue du Mondial 98", montpellier)
                )
            );

            // ==========================
            // CINÉMAS
            // ==========================

            List<Cinema> cinemas = cinemaRepository.saveAll(
                List.of(
                    new Cinema(null, "Distopia Capitole", addresses.get(0)),
                    new Cinema(null, "Distopia Toulouse Centre", addresses.get(1)),
                    new Cinema(null, "Distopia Bordeaux", addresses.get(2)),
                    new Cinema(null, "Distopia Chartrons", addresses.get(3)),
                    new Cinema(null, "Distopia Paris", addresses.get(4)),
                    new Cinema(null, "Distopia Rivoli", addresses.get(5)),
                    new Cinema(null, "Distopia Bellecour", addresses.get(6)),
                    new Cinema(null, "Distopia Confluence", addresses.get(7)),
                    new Cinema(null, "Distopia Comédie", addresses.get(8)),
                    new Cinema(null, "Distopia Odysseum", addresses.get(9))
                )
            );

            // ==========================
            // FILMS
            // ==========================

            List<Movie> movies = movieRepository.saveAll(
                List.of(
                    new Movie(null, "Interstellar",
                        "Un voyage à travers l'espace et le temps.", 169),

                    new Movie(null, "Inception",
                        "Une exploration du monde des rêves.", 148),

                    new Movie(null, "Avatar",
                        "Une aventure sur la planète Pandora.", 162),

                    new Movie(null, "Dune",
                        "Une aventure sur la planète Arrakis.", 155),

                    new Movie(null, "Dune : Deuxième partie",
                        "Paul Atréides rejoint les Fremen.", 166),

                    new Movie(null, "Harry Potter à l'école des sorciers",
                        "Un jeune sorcier découvre le monde de la magie.", 152),

                    new Movie(null, "Harry Potter et la Chambre des secrets",
                        "Une mystérieuse menace apparaît à Poudlard.", 161),

                    new Movie(null, "Le Roi Lion",
                        "Simba part à la découverte de son destin.", 88),

                    new Movie(null, "Ratatouille",
                        "Un rat rêve de devenir un grand chef cuisinier.", 111),

                    new Movie(null, "Titanic",
                        "Une histoire d'amour à bord du célèbre paquebot.", 194)
                )
            );

            // ==========================
            // SÉANCES
            // ==========================

            LocalDate date = LocalDate.now().plusDays(1);

            List<Screening> screenings = screeningRepository.saveAll(
                List.of(

                    // Distopia Capitole
                    // Interstellar : 3 séances

                    new Screening(null,
                        date.atTime(10, 30),
                        movies.get(0), cinemas.get(0)),

                    new Screening(null,
                        date.atTime(14, 0),
                        movies.get(0), cinemas.get(0)),

                    new Screening(null,
                        date.atTime(19, 30),
                        movies.get(0), cinemas.get(0)),

                    new Screening(null,
                        date.atTime(18, 0),
                        movies.get(1), cinemas.get(0)),

                    // Distopia Toulouse Centre

                    new Screening(null,
                        date.atTime(14, 30),
                        movies.get(0), cinemas.get(1)),

                    new Screening(null,
                        date.atTime(20, 0),
                        movies.get(2), cinemas.get(1)),

                    // Distopia Bordeaux
                    // Dune : 2 séances

                    new Screening(null,
                        date.atTime(14, 0),
                        movies.get(3), cinemas.get(2)),

                    new Screening(null,
                        date.atTime(20, 30),
                        movies.get(3), cinemas.get(2)),

                    // Distopia Chartrons

                    new Screening(null,
                        date.atTime(16, 0),
                        movies.get(4), cinemas.get(3)),

                    new Screening(null,
                        date.plusDays(1).atTime(18, 0),
                        movies.get(4), cinemas.get(3)),

                    // Distopia Paris

                    new Screening(null,
                        date.atTime(15, 0),
                        movies.get(3), cinemas.get(4)),

                    new Screening(null,
                        date.atTime(20, 0),
                        movies.get(5), cinemas.get(4)),

                    // Distopia Rivoli

                    new Screening(null,
                        date.atTime(14, 0),
                        movies.get(5), cinemas.get(5)),

                    new Screening(null,
                        date.atTime(18, 0),
                        movies.get(6), cinemas.get(5)),

                    // Distopia Bellecour

                    new Screening(null,
                        date.atTime(10, 0),
                        movies.get(7), cinemas.get(6)),

                    new Screening(null,
                        date.atTime(15, 0),
                        movies.get(7), cinemas.get(6)),

                    // Distopia Confluence

                    new Screening(null,
                        date.atTime(16, 30),
                        movies.get(8), cinemas.get(7)),

                    // Distopia Comédie

                    new Screening(null,
                        date.atTime(20, 30),
                        movies.get(9), cinemas.get(8)),

                    // Distopia Odysseum

                    new Screening(null,
                        date.atTime(14, 0),
                        movies.get(2), cinemas.get(9)),

                    new Screening(null,
                        date.plusDays(1).atTime(19, 0),
                        movies.get(2), cinemas.get(9))
                )
            );

            // ==========================
            // UTILISATEURS
            // ==========================

            userRepository.save(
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
                new Booking(null, user, screenings.get(0), 2)
            );

            bookingRepository.save(
                new Booking(null, user, screenings.get(1), 1)
            );

            // ==========================
            // RÉCAPITULATIF
            // ==========================

            System.out.println("==============================");
            System.out.println("Base Distopia initialisée !");
            System.out.println("==============================");
            System.out.println("Villes : " + cityRepository.count());
            System.out.println("Adresses : " + addressRepository.count());
            System.out.println("Cinémas : " + cinemaRepository.count());
            System.out.println("Films : " + movieRepository.count());
            System.out.println("Séances : " + screeningRepository.count());
            System.out.println("Utilisateurs : " + userRepository.count());
            System.out.println("Réservations : " + bookingRepository.count());
            System.out.println("==============================");
        };
    }
}
