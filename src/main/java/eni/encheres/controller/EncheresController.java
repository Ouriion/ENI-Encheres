package eni.encheres.controller;

import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@SessionAttributes({"utilisateurConnecte"})
public class EncheresController {

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

    @GetMapping()
    public String getIndex() {
        return "index";
    }

}
