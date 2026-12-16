package fr.fms.SpringDistopiaMvc.web;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.fms.SpringDistopiaMvc.business.ScreeningService;

@Controller
public class HomeController {

    private final ScreeningService screeningService;

    public HomeController(ScreeningService screeningService) {
        this.screeningService = screeningService;
    }

    @GetMapping("/")
    public String index(
            @RequestParam(name = "page", defaultValue = "0") int page,
            Model model) {

        Page<Object[]> programming =
            screeningService.getDistinctMoviesAndCinemas(
                PageRequest.of(Math.max(0, page), 5)
            );

        model.addAttribute("programming", programming.getContent());
        model.addAttribute("currentPage", programming.getNumber());
        model.addAttribute("totalPages", programming.getTotalPages());
        model.addAttribute("totalElements", programming.getTotalElements());

        return "index";
    }
}
