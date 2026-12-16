package fr.fms.SpringDistopiaMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import fr.fms.SpringDistopiaMvc.business.ScreeningService;

@Controller
public class HomeController {

    private final ScreeningService screeningService;

    public HomeController(ScreeningService screeningService) {
        this.screeningService = screeningService;
    }

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("programming",
                screeningService.getDistinctMoviesAndCinemas());

        return "index";
    }
}
