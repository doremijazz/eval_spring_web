package fr.fms.SpringDistopiaMvc.web;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import fr.fms.SpringDistopiaMvc.business.CinemaService;
import fr.fms.SpringDistopiaMvc.business.CityService;
import fr.fms.SpringDistopiaMvc.entities.City;

@Controller
@RequestMapping("/cities")
public class CityController {

    private final CityService cityService;
    private final CinemaService cinemaService;

    public CityController(CityService cityService,
                          CinemaService cinemaService) {
        this.cityService = cityService;
        this.cinemaService = cinemaService;
    }

    @GetMapping
    public String getAll(
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model) {

        model.addAttribute("cities", cityService.getCityByNameContains(keyword));
        model.addAttribute("keyword", keyword);

        return "cities/index";
    }

    @GetMapping("/{id}/cinemas")
    public String getCinemasByCity(
            @PathVariable Long id,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model) {

        City city = cityService.getCityById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ville introuvable"
                ));

        model.addAttribute("city", city);

        model.addAttribute("cinemas",
                cinemaService.getByCityIdAndName(id, keyword));

        model.addAttribute("keyword", keyword);

        return "cinemas/index";
    }
}
