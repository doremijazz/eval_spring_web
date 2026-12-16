package fr.fms.SpringDistopiaMvc.web;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import fr.fms.SpringDistopiaMvc.business.CinemaService;
import fr.fms.SpringDistopiaMvc.business.CityService;
import fr.fms.SpringDistopiaMvc.business.MovieService;
import fr.fms.SpringDistopiaMvc.business.ScreeningService;
import fr.fms.SpringDistopiaMvc.entities.Cinema;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;


@Controller
@RequestMapping("/cinemas")
public class CinemaController {
    private final CinemaService cinemaService;
    private final CityService cityService;
    private final ScreeningService screeningService;
    private final MovieService movieService;

    public CinemaController(CinemaService cinemaService, CityService cityService,MovieService movieService, ScreeningService screeningService){
        this.cinemaService = cinemaService;
        this.cityService = cityService;
        this.screeningService = screeningService;
        this.movieService = movieService;
    }

    @GetMapping("/{id}")
    public String getCinema(@PathVariable Long id, Model model) {

        Cinema cinema = cinemaService.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cinéma introuvable"
                ));

        model.addAttribute("cinema", cinema);

        return "cinemas/details";
    }

    @GetMapping("/{id}/movies")
    public String getMoviesByCinema(
            @PathVariable Long id,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model) {

        Cinema cinema = cinemaService.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cinéma introuvable"
                ));

        model.addAttribute("cinema", cinema);

        model.addAttribute("movies",
                movieService.getByCinemaIdAndTitle(id, keyword));

        model.addAttribute("keyword", keyword);

        return "movies/index";
    }
    
}
