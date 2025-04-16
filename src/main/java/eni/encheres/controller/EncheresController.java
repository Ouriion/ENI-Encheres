package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Enchere;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class EncheresController {

    private final EnchereService enchereService;
    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;

    public EncheresController(EnchereService enchereService, UtilisateurService utilisateurService, ArticleVenduService articleVenduService) {
        this.enchereService = enchereService;
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
    }

    @PostMapping("/creer-enchere")
    public String creerEnchere(
            @ModelAttribute("enchere") Enchere enchere,
            @RequestParam("idUser") long idUtilisateur,
            @RequestParam("idArticle") long idArticle,
            RedirectAttributes redirectAttributes,
            BindingResult result,
            Model model
    ) {
        Utilisateur utilisateur = utilisateurService.getUserById(idUtilisateur);
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticle);
        enchere.setUtilisateur(utilisateur);
        enchere.setArticleVendu(articleVendu);
        enchere.setDateEnchere(LocalDate.now());

        Enchere derniereEnchere = enchereService.getHighestPriceByNoArticle(idArticle);
        float minValue;
        if(derniereEnchere != null) {
            minValue = enchere.getMontantEnchere();
        } else {
            minValue = articleVendu.getMiseAPrix();
        }
        model.addAttribute("articleVendu", articleVendu);
        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("derniereEnchere", derniereEnchere);
        model.addAttribute("minValue", minValue);
        model.addAttribute("dateDuJour", LocalDate.now());
        model.addAttribute("enchere", new Enchere());
        model.addAttribute("uploadPath", "ImageUpload/");

        try {
            enchereService.createEnchere(enchere, minValue);
        } catch (BusinessException e) {
            String errorMessage = e.getKeys().getFirst();
            // recupere toutes les données dont on a besoin
            e.getKeys().forEach(key -> {
                ObjectError objectError = new ObjectError("globalError", key);
                result.addError(objectError);
            });
            model.addAttribute("success", false);
            model.addAttribute("errorMessage", errorMessage);
            return "vente/view-details-vente";
        }

        redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.enchere");
        redirectAttributes.addFlashAttribute("success", true);
        return "redirect:/details-vente?id=" + idArticle;
    }

}
