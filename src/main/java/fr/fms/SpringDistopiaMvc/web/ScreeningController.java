package fr.fms.SpringDistopiaMvc.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.ui.Model;

import fr.fms.SpringDistopiaMvc.business.ScreeningService;
import fr.fms.SpringDistopiaMvc.entities.Screening;

public class ScreeningController {

    private final ScreeningService screeningService;

    public ScreeningController(ScreeningService screeningService){
        this.screeningService = screeningService;
    }

    @GetMapping("/{id}")
    public String getScreening(@PathVariable Long id, Model model) {

        Screening screening = screeningService.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Séance introuvable"
                ));

        model.addAttribute("screening", screening);

        return "screenings/details";
    }
    
}
