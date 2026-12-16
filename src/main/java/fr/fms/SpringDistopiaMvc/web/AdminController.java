package fr.fms.SpringDistopiaMvc.web;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import fr.fms.SpringDistopiaMvc.business.*;
import fr.fms.SpringDistopiaMvc.entities.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CityService cityService;
    private final AddressService addressService;
    private final CinemaService cinemaService;
    private final MovieService movieService;
    private final ScreeningService screeningService;
    private final UserService userService;
    private final BookingService bookingService;

    public AdminController(
            CityService cityService,
            AddressService addressService,
            CinemaService cinemaService,
            MovieService movieService,
            ScreeningService screeningService,
            UserService userService,
            BookingService bookingService) {

        this.cityService = cityService;
        this.addressService = addressService;
        this.cinemaService = cinemaService;
        this.movieService = movieService;
        this.screeningService = screeningService;
        this.userService = userService;
        this.bookingService = bookingService;
    }

    // ==========================
    // TABLEAU DE BORD
    // ==========================

    @GetMapping
    public String index(Model model) {

        model.addAttribute("cityCount",
            cityService.countCities());

        model.addAttribute("addressCount",
            addressService.countAddresses());

        model.addAttribute("cinemaCount",
            cinemaService.countCinemas());

        model.addAttribute("movieCount",
            movieService.countMovies());

        model.addAttribute("screeningCount",
            screeningService.countScreenings());


        model.addAttribute("bookingCount",
            bookingService.countBookings());

        return "admin/index";
    }

    // ==========================
    // VILLES
    // ==========================

    @GetMapping("/cities")
    public String getCities(Model model) {

        model.addAttribute("cities",
            cityService.getAllCities());

        return "admin/cities/index";
    }

    @GetMapping("/cities/add")
    public String addCity(Model model) {

        model.addAttribute("city", new City());

        return "admin/cities/add";
    }

    @PostMapping("/cities/add")
    public String saveCity(
            @RequestParam String name,
            @RequestParam String postalCode) {

        cityService.saveCity(
            new City(null, name, postalCode)
        );

        return "redirect:/admin/cities";
    }

    @GetMapping("/cities/{id}/edit")
    public String editCity(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("city",
            cityService.getCityById(id).orElseThrow(
                () -> notFound("Ville")
            ));

        return "admin/cities/edit";
    }

    @PostMapping("/cities/{id}/edit")
    public String updateCity(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String postalCode) {

        cityService.updateCity(id, name, postalCode)
            .orElseThrow(() -> notFound("Ville"));

        return "redirect:/admin/cities";
    }

    @PostMapping("/cities/{id}/delete")
    public String deleteCity(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {
            cityService.deleteCityById(id);
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "Cette ville est utilisée par une adresse.");
        }

        return "redirect:/admin/cities";
    }

    // ==========================
    // ADRESSES
    // ==========================

    @GetMapping("/addresses")
    public String getAddresses(Model model) {

        model.addAttribute("addresses",
            addressService.getAllAddresses());

        return "admin/addresses/index";
    }

    @GetMapping("/addresses/add")
    public String addAddress(Model model) {

        model.addAttribute("address", new Address());

        model.addAttribute("cities",
            cityService.getAllCities());

        return "admin/addresses/add";
    }

    @PostMapping("/addresses/add")
    public String saveAddress(
            @RequestParam String street,
            @RequestParam Long cityId) {

        City city = cityService.getCityById(cityId)
            .orElseThrow(() -> notFound("Ville"));

        addressService.saveAddress(
            new Address(null, street, city)
        );

        return "redirect:/admin/addresses";
    }

    @GetMapping("/addresses/{id}/edit")
    public String editAddress(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("address",
            addressService.getAddressById(id)
                .orElseThrow(() -> notFound("Adresse")));

        model.addAttribute("cities",
            cityService.getAllCities());

        return "admin/addresses/edit";
    }

    @PostMapping("/addresses/{id}/edit")
    public String updateAddress(
            @PathVariable Long id,
            @RequestParam String street,
            @RequestParam Long cityId) {

        City city = cityService.getCityById(cityId)
            .orElseThrow(() -> notFound("Ville"));

        addressService.updateAddress(id, street, city)
            .orElseThrow(() -> notFound("Adresse"));

        return "redirect:/admin/addresses";
    }

    @PostMapping("/addresses/{id}/delete")
    public String deleteAddress(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {
            addressService.deleteAddressById(id);
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "Cette adresse est utilisée par un cinéma.");
        }

        return "redirect:/admin/addresses";
    }

    // ==========================
    // CINEMAS
    // ==========================

    @GetMapping("/cinemas")
    public String getCinemas(Model model) {

        model.addAttribute("cinemas",
            cinemaService.getAllCinemas());

        return "admin/cinemas/index";
    }

    @GetMapping("/cinemas/add")
    public String addCinema(Model model) {

        model.addAttribute("cinema", new Cinema());

        model.addAttribute("addresses",
            addressService.getAllAddresses());

        return "admin/cinemas/add";
    }

    @PostMapping("/cinemas/add")
    public String saveCinema(
            @RequestParam String name,
            @RequestParam Long addressId) {

        Address address = addressService
            .getAddressById(addressId)
            .orElseThrow(() -> notFound("Adresse"));

        cinemaService.saveCinema(
            new Cinema(null, name, address)
        );

        return "redirect:/admin/cinemas";
    }

    @GetMapping("/cinemas/{id}/edit")
    public String editCinema(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("cinema",
            cinemaService.getById(id)
                .orElseThrow(() -> notFound("Cinéma")));

        model.addAttribute("addresses",
            addressService.getAllAddresses());

        return "admin/cinemas/edit";
    }

    @PostMapping("/cinemas/{id}/edit")
    public String updateCinema(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam Long addressId) {

        Address address = addressService
            .getAddressById(addressId)
            .orElseThrow(() -> notFound("Adresse"));

        cinemaService.updateCinema(id, name, address)
            .orElseThrow(() -> notFound("Cinéma"));

        return "redirect:/admin/cinemas";
    }

    @PostMapping("/cinemas/{id}/delete")
    public String deleteCinema(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {
            cinemaService.deleteCinemaById(id);
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "Ce cinéma possède des séances.");
        }

        return "redirect:/admin/cinemas";
    }

    // ==========================
    // FILMS
    // ==========================

    @GetMapping("/movies")
    public String getMovies(Model model) {

        model.addAttribute("movies",
            movieService.getAllMovies());

        return "admin/movies/index";
    }

    @GetMapping("/movies/add")
    public String addMovie(Model model) {

        model.addAttribute("movie", new Movie());

        return "admin/movies/add";
    }

    @PostMapping("/movies/add")
    public String saveMovie(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam int duration) {

        movieService.saveMovie(
            new Movie(null, title, description, duration)
        );

        return "redirect:/admin/movies";
    }

    @GetMapping("/movies/{id}/edit")
    public String editMovie(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("movie",
            movieService.getMovieById(id)
                .orElseThrow(() -> notFound("Film")));

        return "admin/movies/edit";
    }

    @PostMapping("/movies/{id}/edit")
    public String updateMovie(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam int duration) {

        movieService.updateMovie(
            id, title, description, duration
        ).orElseThrow(() -> notFound("Film"));

        return "redirect:/admin/movies";
    }

    @PostMapping("/movies/{id}/delete")
    public String deleteMovie(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {
            movieService.deleteMovieById(id);
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "Ce film est associé à des séances.");
        }

        return "redirect:/admin/movies";
    }

    // ==========================
    // SEANCES
    // ==========================

    @GetMapping("/screenings")
    public String getScreenings(Model model) {

        model.addAttribute("screenings",
            screeningService.getAllScreenings());

        return "admin/screenings/index";
    }

    @GetMapping("/screenings/add")
    public String addScreening(Model model) {

        model.addAttribute("screening", new Screening());

        model.addAttribute("movies",
            movieService.getAllMovies());

        model.addAttribute("cinemas",
            cinemaService.getAllCinemas());

        return "admin/screenings/add";
    }

    @PostMapping("/screenings/add")
    public String saveScreening(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dateTime,
            @RequestParam Long movieId,
            @RequestParam Long cinemaId) {

        Movie movie = movieService.getMovieById(movieId)
            .orElseThrow(() -> notFound("Film"));

        Cinema cinema = cinemaService.getById(cinemaId)
            .orElseThrow(() -> notFound("Cinéma"));

        screeningService.saveScreening(
            new Screening(null, dateTime, movie, cinema)
        );

        return "redirect:/admin/screenings";
    }

    @GetMapping("/screenings/{id}/edit")
    public String editScreening(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("screening",
            screeningService.getById(id)
                .orElseThrow(() -> notFound("Séance")));

        model.addAttribute("movies",
            movieService.getAllMovies());

        model.addAttribute("cinemas",
            cinemaService.getAllCinemas());

        return "admin/screenings/edit";
    }

    @PostMapping("/screenings/{id}/edit")
    public String updateScreening(
            @PathVariable Long id,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dateTime,
            @RequestParam Long movieId,
            @RequestParam Long cinemaId) {

        Movie movie = movieService.getMovieById(movieId)
            .orElseThrow(() -> notFound("Film"));

        Cinema cinema = cinemaService.getById(cinemaId)
            .orElseThrow(() -> notFound("Cinéma"));

        screeningService.updateScreening(
            id, dateTime, movie, cinema
        ).orElseThrow(() -> notFound("Séance"));

        return "redirect:/admin/screenings";
    }

    @PostMapping("/screenings/{id}/delete")
    public String deleteScreening(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        try {
            screeningService.deleteIfExists(id);
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "Cette séance possède des réservations.");
        }

        return "redirect:/admin/screenings";
    }

    // ==========================
    // RESERVATIONS
    // ==========================

    @GetMapping("/bookings")
    public String getBookings(Model model) {

        model.addAttribute("bookings",
            bookingService.getAllBookings());

        return "admin/bookings/index";
    }

    @PostMapping("/bookings/{id}/delete")
    public String deleteBooking(
            @PathVariable Long id,
            RedirectAttributes redirect) {

        if (bookingService.deleteIfExists(id)) {

            redirect.addFlashAttribute("success",
                "La réservation a été annulée.");

        } else {

            redirect.addFlashAttribute("error",
                "Réservation introuvable.");
        }

        return "redirect:/admin/bookings";
    }

    // ==========================
    // ERREUR 404
    // ==========================

    private ResponseStatusException notFound(String entity) {

        return new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            entity + " introuvable"
        );
    }
}