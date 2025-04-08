package eni.encheres.controller;

import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@SessionAttributes({"utilisateurConnecte"})
public class EncheresController {

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

    @GetMapping()
    public String getIndex(Model model) {
        return "index";
    }

}
