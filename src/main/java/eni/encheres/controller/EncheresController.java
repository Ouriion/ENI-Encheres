package eni.encheres.controller;

import eni.encheres.bll.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Enchere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Controller
@SessionAttributes({"categoriesSession"})
public class EncheresController {

    @Autowired
    ArticleVenduService articleVenduService;

    @GetMapping()
    public String getIndex(Model model) {
        List<ArticleVendu> articles = articleVenduService.consulterArticles();
        model.addAttribute("articles", articles);
        model.addAttribute("today", LocalDate.now());
        return "index";
    }

    @ModelAttribute("categoriesSession")
    public List<Categorie> loadCategories() {
        System.out.println("Chargement des categories");
        return articleVenduService.consulterCategories();
    }

}
