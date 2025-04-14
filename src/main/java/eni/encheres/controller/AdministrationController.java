package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes({ "utilisateurConnecte" })
public class AdministrationController {

    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;
    private final EnchereService enchereService;
    private final RetraitService retraitService;

    public AdministrationController(UtilisateurService utilisateurService, ArticleVenduService articleVenduService, EnchereService enchereService, RetraitService retraitService) {
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
        this.enchereService = enchereService;
        this.retraitService = retraitService;
    }

    @GetMapping("administration")
    String getAdministration(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "administration/administration.html";
    }

    @RequestMapping("/administration/delete")
    String deleteUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        utilisateurService.deleteUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }

    @RequestMapping("/administration/desactivate")
    String desactivateUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        List<ArticleVendu> articlesConcernes =  new ArrayList<>(articleVenduService.consulterArticlesParVendeurEnCours(userId));
        articlesConcernes.addAll(articleVenduService.consulterArticlesParVendeurNonDebutees(userId));
        utilisateurService.desactivateUser(userId);
        if(!articlesConcernes.isEmpty()) retraitService.supprimerRetraitsParNoArticles(articlesConcernes.stream().map(ArticleVendu::getNoArticle).toList());
        enchereService.supprimerEncheresParEnchereur(userId);
        articleVenduService.supprimerArticlesParVendeur(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }

    @RequestMapping("/administration/reactivate")
    String reactivateUser(
            Model model,
            @RequestParam(value = "user", required = true) long userId
    ) {
        utilisateurService.reactivateUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration.html";
    }
}
