package eni.encheres.controller;

import eni.encheres.bll.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Enchere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class EncheresController {

    @Autowired
    ArticleVenduService articleVenduService;

    @GetMapping()
    public String getIndex(Model model) {

        List<ArticleVendu> films = articleVenduService.consulterArticles();
        model.addAttribute("films", films);
        List<ArticleVendu> articles = articleVenduService.consulterArticles();
        model.addAttribute("articles", articles);
        return "index";
    }

}
