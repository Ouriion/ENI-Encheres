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
import org.thymeleaf.util.StringUtils;

import java.lang.reflect.Array;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;

@Controller
@SessionAttributes({"categoriesSession", "utilisateurConnecte"})
public class EncheresController {

    @Autowired
    ArticleVenduService articleVenduService;

    @GetMapping()
    public String getListEncheres(Model model) {
        LocalDate today = LocalDate.now();
        List<ArticleVendu> allArticles = articleVenduService.consulterArticles();
        List<ArticleVendu> todayArticles = allArticles.stream().filter(articleVendu -> articleVendu.getDateFinEncheres().isAfter(today) || articleVendu.getDateFinEncheres().isEqual(today)).toList();
        model.addAttribute("articles", todayArticles);
        model.addAttribute("categorieSearch", null);
        model.addAttribute("recherche", null);
        model.addAttribute("typeArticleRadio", "achats");
        model.addAttribute("status", null);
        return "index";
    }

    @PostMapping()
    public String searchEncheres(
            Model model,
            @RequestParam("categorieSearchNo") String categorieSearchNo,
            @RequestParam("recherche") String recherche,
            @RequestParam(value = "typeArticleRadio", required = false) String typeArticleRadio,
            @RequestParam(value = "status", required = false) String[] status
    ) {
        System.out.println("sent :: " + typeArticleRadio + ' ' + Arrays.toString(status));

        LocalDate today = LocalDate.now();
        List<ArticleVendu> allArticles = articleVenduService.consulterArticles();
        List<ArticleVendu> todayArticles = allArticles.stream().filter(articleVendu -> articleVendu.getDateFinEncheres().isAfter(today) || articleVendu.getDateFinEncheres().isEqual(today)).toList();

        if(recherche != null || !recherche.isEmpty()) {
            todayArticles = todayArticles.stream().filter(articleVendu -> articleVendu.getNomArticle().contains(recherche)).toList();
        }
        if(categorieSearchNo != null) {
            int numeroCategorie = Integer.parseInt(categorieSearchNo);
             if(numeroCategorie != 0) {
                 todayArticles = todayArticles.stream().filter(articleVendu -> articleVendu.getCategorie().getNoCategorie() == numeroCategorie).toList();
             }
        }
        model.addAttribute("articles", todayArticles);
        model.addAttribute("categorieSearch", categorieSearchNo);
        model.addAttribute("recherche", recherche);
        model.addAttribute("typeArticleRadio", typeArticleRadio);
        model.addAttribute("status", StringUtils.join(status, " "));
        return "index";
    }

    @ModelAttribute("categoriesSession")
    public List<Categorie> loadCategories() {
        System.out.println("Chargement des categories");
        return articleVenduService.consulterCategories();
    }

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

}
