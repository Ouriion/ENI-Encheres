package eni.encheres.controller;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Enchere;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class EncheresController {

    @GetMapping()
    public String getIndex(Model model) {
        List<ArticleVendu> films = articleVenduService.consulterFilms();
        model.addAttribute("films", films);
        return "index";
    }

}
