package fr.fms.SpringDistopiaMvc.web;

import fr.fms.SpringDistopiaMvc.business.ScreeningService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import fr.fms.SpringDistopiaMvc.business.MovieService;
import fr.fms.SpringDistopiaMvc.entities.Cinema;
import fr.fms.SpringDistopiaMvc.entities.City;
import fr.fms.SpringDistopiaMvc.entities.Movie;
@Controller
@RequestMapping("/movies")
public class MovieController {
    private final ScreeningService screeningService;
    private final MovieService movieService;

    public MovieController(MovieService movieService, ScreeningService screeningService){
        this.movieService = movieService;
        this.screeningService = screeningService;
    }

    @GetMapping("/{id}")
    public String getMovie(@PathVariable Long id, Model model) {

        Movie movie = movieService.getMovieById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Movie introuvable"
                ));

        model.addAttribute("movie", movie);

        return "movies/details";
    }

    @GetMapping("/{id}/screenings")
    public String getScreenings(
            @PathVariable Long id,
            @RequestParam Long cinemaId,
            Model model) {

        Movie movie = movieService.getMovieById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Film introuvable"
                ));

        model.addAttribute("movie", movie);

        model.addAttribute("screenings",
                screeningService.getByMovieAndCinema(id, cinemaId));

        return "screenings/index";
    }
        
    
}
