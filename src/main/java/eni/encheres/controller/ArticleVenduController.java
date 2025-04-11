package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.util.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

@Controller
@SessionAttributes({ "categoriesSession", "utilisateurConnecte" })
public class ArticleVenduController {

    private final ArticleVenduService articleVenduService;
    private final EnchereService enchereService;
    private final UtilisateurService utilisateurService;
    private final CategorieService categorieService;

    public ArticleVenduController(ArticleVenduService articleVenduService, EnchereService enchereService, UtilisateurService utilisateurService, CategorieService categorieService) {
        this.articleVenduService = articleVenduService;
        this.enchereService = enchereService;
        this.utilisateurService = utilisateurService;
        this.categorieService = categorieService;
    }

    @GetMapping("/login")
    String displayLoginForm() {
        return "utilisateur/login";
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

    @GetMapping()
    public String getListArticleVendu(Model model) {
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
    public String searchArticleVendu(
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

    @GetMapping("/creer-vente")
    public String creerVente(Model model) {
        model.addAttribute("articleVendu", new ArticleVendu());
        model.addAttribute("retrait", new Retrait());
        return "vente/view-creer-vente";
    }

    @PostMapping("/creer-vente")
    public String creerVente( @ModelAttribute("articleVendu") ArticleVendu articleVendu,
                              @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte) {
        System.out.println(utilisateurConnecte.getPseudo());
        if(utilisateurConnecte != null && utilisateurConnecte.getNoUtilisateur() > 1) {
            System.out.println("Utilisateur connecté " + utilisateurConnecte.getPseudo());
            try{
                articleVendu.setUtilisateur(utilisateurConnecte);
                articleVenduService.creerArticleVendu(articleVendu);
                return "redirect:/";
            } catch (Error e) {
                System.err.println(e.getMessage());
            }

        }

      return null;
    }

    @GetMapping("/details-vente")
    public String displayDetailVente(
            @RequestParam("id") Long idArticleVendu,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticleVendu);
        // A garder pour les tests
//        articleVendu.setDateFinEncheres(LocalDate.now().minusDays(1));
        Enchere enchere = enchereService.getHighestPriceByNoArticle(idArticleVendu);
        float minValue;
        if(enchere != null) {
            minValue = enchere.getMontantEnchere();
        } else {
            minValue = articleVendu.getMiseAPrix();
        }
        model.addAttribute("minValue", minValue);
        model.addAttribute("articleVendu", articleVendu);
        model.addAttribute("derniereEnchere", enchere);
        model.addAttribute("utilisateur", utilisateurConnecte);
        model.addAttribute("dateDuJour", LocalDate.now());
        model.addAttribute("enchere", new Enchere());
        model.addAttribute("errorMessage", "");

        return "vente/view-details-vente";
    }


}
