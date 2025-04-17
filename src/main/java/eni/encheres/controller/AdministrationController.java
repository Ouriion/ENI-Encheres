package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/administration")
public class AdministrationController {

    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;
    private final EnchereService enchereService;
    private final RetraitService retraitService;
    private final CategorieService categorieService;

    public AdministrationController(UtilisateurService utilisateurService, ArticleVenduService articleVenduService, EnchereService enchereService, RetraitService retraitService, CategorieService categorieService) {
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
        this.enchereService = enchereService;
        this.retraitService = retraitService;
        this.categorieService = categorieService;
    }

    @GetMapping
    String getAdministration(
            Model model,
            @ModelAttribute("categorieNew") Categorie categorieNew) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        model.addAttribute("categories", categorieService.consulterCategories());

        return "administration/administration";
    }

    @RequestMapping("/delete")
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

    @RequestMapping("/desactivate")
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

    @RequestMapping("/reactivate")
    String reactivateUser(
            Model model,
            @RequestParam(value = "user") long userId
    ) {
        utilisateurService.reactivateUser(userId);
        model.addAttribute("utilisateurs", utilisateurService.getAllUsers());
        return "/administration/administration";
    }

    @PostMapping("/category/modify")
    String modifyCategory(
            Model model,
            @ModelAttribute("categorie") Categorie categorie,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes

    ) {
        if (!bindingResult.hasErrors()) {
            try {
                categorieService.modifyCategorie(categorie);
            } catch (BusinessException e) {
                System.err.println(e.getKeys());
                List<String> listErrors = e.getKeys();
                model.addAttribute("listErrors", listErrors);
                redirectAttributes.addFlashAttribute("listErrors", listErrors);
            }
        }

        return "redirect:/administration?tab=categories";
    }

    @PostMapping("/category/delete")
    String deleteCategory(
            Model model,
            @ModelAttribute("categorie") Categorie categorie,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes
    ) {
        if (!bindingResult.hasErrors()) {
            try {
                categorieService.deleteCategorie(categorie.getNoCategorie());
            } catch (BusinessException e) {
                System.err.println(e.getKeys());
                List<String> listErrors = e.getKeys();
                model.addAttribute("listErrors", listErrors);
                redirectAttributes.addFlashAttribute("listErrors", listErrors);
            }
        }

        return "redirect:/administration?tab=categories";
    }

    @PostMapping("/category/add")
    String addCategory(
            Model model,
            @ModelAttribute("categorie") Categorie categorie,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes
    ) {
        if (!bindingResult.hasErrors()) {
            try {
                categorieService.createCategorie(categorie);
            } catch (BusinessException e) {
                System.err.println(e.getKeys());
                List<String> listErrors = e.getKeys();
                model.addAttribute("listErrors", listErrors);
                redirectAttributes.addFlashAttribute("listErrors", listErrors);
            }
        }
        return "redirect:/administration?tab=categories";
    }
}
