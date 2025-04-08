package eni.encheres.controller;

import eni.encheres.bll.articleVendu.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes({ "categoriesEnSession" })
public class ArticleVenduController {

    private final ArticleVenduService articleVenduService;

    public ArticleVenduController(ArticleVenduService articleVenduService) {
        this.articleVenduService = articleVenduService;
    }

    @GetMapping("/creer-vente")
    public String creerVente(Model model) {
        model.addAttribute("articleVendu", new ArticleVendu());
        model.addAttribute("retrait", new Retrait());
            return "vente/view-creer-vente";

    }

    @ModelAttribute("categoriesEnSession")
    public List<Categorie> chargerGenres() {
        System.out.println("Chargement en Session - CATEGORIES");
        return articleVenduService.consulterCategories();
    }
}
