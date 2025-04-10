package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes({ "categoriesSession", "utilisateurConnecte" })
public class ArticleVenduController {

    private final ArticleVenduService articleVenduService;
    private final CategorieService categorieService;

    public ArticleVenduController(ArticleVenduService articleVenduService, CategorieService categorieService) {
        this.articleVenduService = articleVenduService;
        this.categorieService = categorieService;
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
            System.out.println("Utilisateur connecté");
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

    @ModelAttribute("categoriesSession")
    public List<Categorie> loadCategories() {
        System.out.println("Chargement des categories");
        return categorieService.consulterCategories();
    }


}
