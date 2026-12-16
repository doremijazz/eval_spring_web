package fr.fms.SpringDistopiaMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.fms.SpringDistopiaMvc.business.UserService;
import fr.fms.SpringDistopiaMvc.entities.User;
import fr.fms.SpringDistopiaMvc.entities.Role;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ==========================
    // CONNEXION
    // ==========================

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ==========================
    // INSCRIPTION
    // ==========================

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        // Vérifier les champs obligatoires

        if (username.isBlank() || password.isBlank()) {

            model.addAttribute("error",
                "Tous les champs sont obligatoires.");

            return "register";
        }

        // Vérifier les mots de passe

        if (!password.equals(confirmPassword)) {

            model.addAttribute("error",
                "Les mots de passe ne correspondent pas.");

            return "register";
        }

        // Vérifier la longueur du mot de passe

        if (password.length() < 8) {

            model.addAttribute("error",
                "Le mot de passe doit contenir au moins 8 caractères.");

            return "register";
        }

        // Vérifier si l'utilisateur existe déjà

        if (userService.getUserByUsername(username) != null) {

            model.addAttribute("error",
                "Ce nom d'utilisateur est déjà utilisé.");

            return "register";
        }

        // Créer l'utilisateur

        User user = new User(
            null,
            username,
            password,
            Role.USER
        );

        userService.saveUser(user);

        return "redirect:/login?registered";
    }
}
