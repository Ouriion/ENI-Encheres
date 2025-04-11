package eni.encheres.controller;

import eni.encheres.bll.utilisateur.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes({ "utilisateurConnecte" })
public class AdministrationController {

    private final UtilisateurService utilisateurService;

    public AdministrationController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("administration")
    String getAdministration(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "administration/administration.html";
    }

    @RequestMapping("/administration/delete")
    String deleteUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        utilisateurService.deleteUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }

    @RequestMapping("/administration/desactivate")
    String desactivateUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        System.out.println("user: " + userId);
        utilisateurService.desactivateUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }

    @RequestMapping("/administration/reactivate")
    String reactivateUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        System.out.println("user: " + userId);
        utilisateurService.reactivateUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }
}
