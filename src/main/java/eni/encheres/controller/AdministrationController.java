package eni.encheres.controller;

import eni.encheres.bll.utilisateur.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
}
