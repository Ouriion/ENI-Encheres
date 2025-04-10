package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.NameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import eni.encheres.bo.Utilisateur;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
    private final UtilisateurService utilisateurService;

    public EncheresController(ArticleVenduService articleVenduService, CategorieService categorieService, UtilisateurService utilisateurService) {
        this.articleVenduService = articleVenduService;
        this.categorieService = categorieService;
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("/login")
    String displayLoginForm() {
        return "utilisateur/login";
    }


    @GetMapping()
    public String getListEncheres(Model model, @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte) {
        LocalDate today = LocalDate.now();
        List<ArticleVendu> allArticles = articleVenduService.consulterArticles();
        List<ArticleVendu> todayArticles = allArticles.stream().filter(articleVendu -> articleVendu.getDateFinEncheres().isAfter(today) || articleVendu.getDateFinEncheres().isEqual(today)).toList();
        List<ArticleVendu> articles;

        if(utilisateurConnecte.getPseudo() != null) {
            allArticles.addAll(articleVenduService.consulterArticlesParEnchereur(utilisateurConnecte.getNoUtilisateur()));
            allArticles.addAll(articleVenduService.consulterArticlesParEnchereurRemportee(utilisateurConnecte.getNoUtilisateur()));
            articles = allArticles;
        } else {
            articles = todayArticles;
        }

        model.addAttribute("articles", articles);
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

        model.addAttribute("typeArticleRadio", typeArticleRadio);
        model.addAttribute("status", StringUtils.join(status, " "));

        List<ArticleVendu> filteredArticles = new ArrayList<>();
        if(utilisateurConnecte.getPseudo() != null) {
            switch (typeArticleRadio) {
                case "ventes":
                    if (status != null) {
                        //mesVentesEnCours, mesVentesNonDebutees, mesVentesTerminees
                        if (Arrays.stream(status).toList().contains("mesVentesEnCours")) {
                            filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurEnCours(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("mesVentesNonDebutees")) {
                            filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurNonDebutees(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("mesVentesTerminees")) {
                            filteredArticles.addAll(articleVenduService.consulterArticlesParVendeurTerminee(utilisateurConnecte.getNoUtilisateur()));
                        }
                    }
                    break;
                case "achats":
                    if (status != null) {
                        //encheresOuvertes, encheresEnCours, encheresRemportees
                        if (Arrays.stream(status).toList().contains("encheresOuvertes")) {
                            //RAS, statut de base de la liste
                            filteredArticles.addAll(allArticles);
                        }
                        if (Arrays.stream(status).toList().contains("encheresEnCours")) {
                            filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereur(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("encheresRemportees")) {
                            filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereurRemportee(utilisateurConnecte.getNoUtilisateur()));
                        }
                    }
                    break;
                default:
                    //par defaut, les trois checkbox sont cochees, on veut donc les encheres ouvertes, les encheres en cours et les encheres remportees
                    filteredArticles.addAll(allArticles);
                    filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereur(utilisateurConnecte.getNoUtilisateur()));
                    filteredArticles.addAll(articleVenduService.consulterArticlesParEnchereurRemportee(utilisateurConnecte.getNoUtilisateur()));
                    break;
            }
        } else {
            filteredArticles = todayArticles;
        }

        List<ArticleVendu> filteredArticlesWithoutDuplicates = new ArrayList<>(
                new LinkedHashSet<>(filteredArticles));

        model.addAttribute("recherche", recherche);
        if(recherche != null || !recherche.isEmpty()) {
            String rechercheTraite = NameUtils.stripDiacritics(recherche).toLowerCase().strip();
            filteredArticlesWithoutDuplicates = filteredArticlesWithoutDuplicates.stream().filter(articleVendu -> {
                String articleNomTraite = NameUtils.stripDiacritics(articleVendu.getNomArticle()).toLowerCase(); //on met tous les caractères en minuscule et on remplace les caracteres speciaux
                return articleNomTraite.contains(rechercheTraite);
            }).toList();
        }

        model.addAttribute("categorieSearch", categorieSearchNo);
        if(categorieSearchNo != null) {
            int numeroCategorie = Integer.parseInt(categorieSearchNo);
            if(numeroCategorie != 0) {
                filteredArticlesWithoutDuplicates = filteredArticlesWithoutDuplicates.stream().filter(articleVendu -> articleVendu.getCategorie().getNoCategorie() == numeroCategorie).toList();
            }
        }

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
    public Utilisateur utilisateurConnecte(@AuthenticationPrincipal UserDetails userDetails) {
        return userDetails == null ? new Utilisateur() : utilisateurService.getUserByPseudo(userDetails.getUsername());
    }

}
