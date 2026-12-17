package fr.fms.SpringDistopiaMvc.web;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import fr.fms.SpringDistopiaMvc.business.*;
import fr.fms.SpringDistopiaMvc.entities.*;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final ScreeningService screeningService;
    private final UserService userService;

    public BookingController(
            BookingService bookingService,
            ScreeningService screeningService,
            UserService userService) {

        this.bookingService = bookingService;
        this.screeningService = screeningService;
        this.userService = userService;
    }

    // Afficher mes réservations

    @GetMapping
    public String index(Principal principal, Model model) {

        model.addAttribute("bookings",
            bookingService
                .getBookingByUserUsername(principal.getName())
                .orElse(new ArrayList<>()));

        return "bookings/index";
    }

    // Afficher le formulaire de réservation

    @GetMapping("/new")
    public String add(
            @RequestParam Long screeningId,
            Model model) {

        Screening screening = screeningService
            .getById(screeningId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Séance introuvable"));

        model.addAttribute("screening", screening);

        return "bookings/add";
    }

    // Enregistrer la réservation

    @PostMapping("/new")
    public String saveBooking(
            @RequestParam Long screeningId,
            @RequestParam int numberOfSeats,
            Principal principal,
            RedirectAttributes redirect) {

        User user = userService
            .getUserByUsername(principal.getName());

        if (user == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND);
        }

        Screening screening = screeningService
            .getById(screeningId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Séance introuvable"));

        if (numberOfSeats < 1) {

            redirect.addFlashAttribute("error",
                "Le nombre de places doit être positif.");

            return "redirect:/bookings/new?screeningId="
                + screeningId;
        }

        if (!screening.getDateTime()
                .isAfter(LocalDateTime.now())) {

            redirect.addFlashAttribute("error",
                "Cette séance est déjà passée.");

            return "redirect:/bookings/new?screeningId="
                + screeningId;
        }

        Booking booking = new Booking(
            null,
            user,
            screening,
            numberOfSeats
        );

        bookingService.saveBooking(booking);

        redirect.addFlashAttribute("success",
            "Votre réservation a été enregistrée.");

        return "redirect:/bookings";
    }

    // Annuler une réservation

    @PostMapping("/{id}/delete")
    public String delete(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirect) {

        Booking booking = bookingService
            .getBookingById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND));

        if (!booking.getUser().getUsername()
                .equals(principal.getName())) {

            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN);
        }

        bookingService.deleteIfExists(id);

        redirect.addFlashAttribute("success",
            "Votre réservation a été annulée.");

        return "redirect:/bookings";
    }
}
