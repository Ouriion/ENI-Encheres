package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import org.springframework.beans.factory.annotation.Autowired;
import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.util.StringUtils;

import java.time.LocalDate;
import java.util.*;



@Controller
@SessionAttributes({"categoriesSession", "utilisateurConnecte"})
public class EncheresController {
  
    private final ArticleVenduService articleVenduService;
    private final CategorieService categorieService;

    public EncheresController(ArticleVenduService articleVenduService, CategorieService categorieService) {
        this.articleVenduService = articleVenduService;
        this.categorieService = categorieService;
    }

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
        model.addAttribute("today", LocalDate.now());
        return "index";
    }

    @PostMapping()
    public String searchEncheres(
            Model model,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @RequestParam("categorieSearchNo") String categorieSearchNo,
            @RequestParam("recherche") String recherche,
            @RequestParam(value = "typeArticleRadio", required = false) String typeArticleRadio,
            @RequestParam(value = "status", required = false) String[] status
    ) {
        System.out.println("sent :: " + typeArticleRadio + ' ' + Arrays.toString(status));

        LocalDate today = LocalDate.now();
        List<ArticleVendu> allArticles = articleVenduService.consulterArticles();
        List<ArticleVendu> todayArticles = allArticles.stream().filter(articleVendu -> articleVendu.getDateFinEncheres().isAfter(today) || articleVendu.getDateFinEncheres().isEqual(today)).toList();

        model.addAttribute("recherche", recherche);
        if(recherche != null || !recherche.isEmpty()) {
            todayArticles = todayArticles.stream().filter(articleVendu -> articleVendu.getNomArticle().contains(recherche)).toList();
        }

        model.addAttribute("categorieSearch", categorieSearchNo);
        if(categorieSearchNo != null) {
            int numeroCategorie = Integer.parseInt(categorieSearchNo);
             if(numeroCategorie != 0) {
                 todayArticles = todayArticles.stream().filter(articleVendu -> articleVendu.getCategorie().getNoCategorie() == numeroCategorie).toList();
             }
        }

        model.addAttribute("typeArticleRadio", typeArticleRadio);
        model.addAttribute("status", StringUtils.join(status, " "));

        List<ArticleVendu> filteredArticles = new ArrayList<>();
        switch(typeArticleRadio) {
            case "achats":
                if(status != null) {
                    //encheresOuvertes, encheresEnCours, encheresRemportees
                    if(Arrays.stream(status).toList().contains("encheresOuvertes")) {
                        //RAS, statut de base de la liste
                        filteredArticles.addAll(todayArticles);
                    }
                    if(Arrays.stream(status).toList().contains("encheresEnCours")) {
                        filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereur(utilisateurConnecte.getNoUtilisateur()));
                    }
                    if(Arrays.stream(status).toList().contains("encheresRemportees")) {
                        filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereurRemportee(utilisateurConnecte.getNoUtilisateur()));
                    }
                }
                break;
            case "ventes":
                if(status != null) {
                    //mesVentesEnCours, mesVentesNonDebutees, mesVentesTerminees
                    if(Arrays.stream(status).toList().contains("mesVentesEnCours")) {
                        filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurEnCours(utilisateurConnecte.getNoUtilisateur()));
                    }
                    if(Arrays.stream(status).toList().contains("mesVentesNonDebutees")) {
                        filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurNonDebutees(utilisateurConnecte.getNoUtilisateur()));
                    }
                    if(Arrays.stream(status).toList().contains("mesVentesTerminees")) {
                        filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurTerminee(utilisateurConnecte.getNoUtilisateur()));
                    }
                }
                break;
            default:
                filteredArticles = todayArticles;
                break;
        }

        List<ArticleVendu> filteredArticlesWithoutDuplicates = new ArrayList<>(
                new LinkedHashSet<>(filteredArticles));
        model.addAttribute("articles", filteredArticlesWithoutDuplicates);

        model.addAttribute("today", LocalDate.now());

        return "index";
    }

    @ModelAttribute("categoriesSession")
    public List<Categorie> loadCategories() {
        System.out.println("Chargement des categories");
        return categorieService.consulterCategories();
    }

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

}
