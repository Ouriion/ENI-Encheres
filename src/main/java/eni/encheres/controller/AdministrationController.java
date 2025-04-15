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

import java.util.List;

@Controller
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
        return "administration/administration";
    }

    @RequestMapping("/administration/delete")
    String deleteUser(
            Model model,
            @RequestParam(value = "user") long userId
    ) {
        // Supprimer les enchères faites par l'utilisateur
        enchereService.supprimerToutesEncheresParEnchereur(userId);

        // Supprimer toutes les enchères associées aux articles vendus par l'utilisateur
        enchereService.supprimerToutesEncheresParVendeur(userId);

        // Supprimer les retraits associés aux articles de l'utilisateur
        retraitService.supprimerTousRetraitsParVendeur(userId);

        // Suppression des articles de l'utilisateur
        articleVenduService.supprimerTousArticlesParVendeur(userId);

        utilisateurService.deleteUser(userId);

        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration";
    }

    @RequestMapping("/administration/desactivate")
    String desactivateUser(
            Model model,
            @RequestParam(value = "user") long userId
    ) {
        utilisateurService.desactivateUser(userId);
        retraitService.supprimerRetraitsEnCoursParVendeur(userId);
        enchereService.supprimerEncheresEnCoursParEnchereur(userId);
        articleVenduService.supprimerArticlesEnCoursParVendeur(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration";
    }

    @RequestMapping("/administration/reactivate")
    String reactivateUser(
            Model model,
            @RequestParam(value = "user") long userId
    ) {
        utilisateurService.reactivateUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration";
    }
}
