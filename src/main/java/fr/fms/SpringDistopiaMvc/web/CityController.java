package fr.fms.SpringDistopiaMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import fr.fms.SpringDistopiaMvc.business.CinemaService;
import fr.fms.SpringDistopiaMvc.business.CityService;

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
    public String getAll(Model model) {
        model.addAttribute("cities", cityService.getAllCities());
        return "cities/index";
    }

    @GetMapping("/{id}/cinemas")
    public String getCinemasByCity(@PathVariable Long id,
                                   Model model) {

        model.addAttribute("city", cityService.getCityById(id));
        model.addAttribute("cinemas", cinemaService.getByCityId(id));

        return "cinemas/index";
    }
}
