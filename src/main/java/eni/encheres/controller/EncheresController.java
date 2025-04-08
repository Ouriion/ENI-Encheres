package eni.encheres.controller;

import eni.encheres.bll.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Enchere;
import org.springframework.beans.factory.annotation.Autowired;
import eni.encheres.bo.Utilisateur;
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
@SessionAttributes({"categoriesSession", "utilisateurConnecte"})
public class EncheresController {

    @Autowired
    ArticleVenduService articleVenduService;

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

    @GetMapping()
    public String getListEncheres(Model model) {
        List<ArticleVendu> articles = articleVenduService.consulterArticles();
        model.addAttribute("articles", articles);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("categorieSearch", null);
        model.addAttribute("recherche", null);
        return "index";
    }

    @PostMapping()
    public String searchEncheres(
            Model model,
            @RequestParam("categorieSearchNo") String categorieSearchNo,
            @RequestParam("recherche") String recherche
    ) {
        System.out.println(categorieSearchNo + " :: " + recherche);
        List<ArticleVendu> articles = articleVenduService.consulterArticles();
        if(recherche != null || !recherche.isEmpty()) {
            articles = articles.stream().filter(articleVendu -> articleVendu.getNomArticle().contains(recherche)).toList();
        }
        if(categorieSearchNo != null) {
            int numeroCategorie = Integer.parseInt(categorieSearchNo);
             if(numeroCategorie != 0) {
                articles = articles.stream().filter(articleVendu -> articleVendu.getCategorie().getNoCategorie() == numeroCategorie).toList();
             }
        }
        model.addAttribute("articles", articles);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("categorieSearch", categorieSearchNo);
        model.addAttribute("recherche", recherche);
        return "index";
    }

    @ModelAttribute("categoriesSession")
    public List<Categorie> loadCategories() {
        System.out.println("Chargement des categories");
        return articleVenduService.consulterCategories();
    }

}
