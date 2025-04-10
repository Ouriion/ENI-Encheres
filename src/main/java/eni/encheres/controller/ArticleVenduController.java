package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes({ "categoriesEnSession", "utilisateurConnecte" })
public class ArticleVenduController {

    private final ArticleVenduService articleVenduService;
    private final UtilisateurService utilisateurService;

    public ArticleVenduController(ArticleVenduService articleVenduService, UtilisateurService utilisateurService) {
        this.articleVenduService = articleVenduService;
        this.utilisateurService = utilisateurService;
    }


    @GetMapping("/creer-vente")
    public String creerVente(Model model,
                             @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte) {
        if(utilisateurConnecte != null && utilisateurConnecte.getNoUtilisateur() > 1) {
            ArticleVendu article = new ArticleVendu();
            Retrait retrait = new Retrait(utilisateurConnecte.getRue(),
                                          utilisateurConnecte.getCodePostal(),
                                          utilisateurConnecte.getVille());
            article.setRetrait(retrait);
            model.addAttribute("articleVendu", article);
            return "vente/view-creer-vente";
        }
        return "redirect:/login";
    }

    @ModelAttribute("categoriesEnSession")
    public List<Categorie> chargerGenres() {
        System.out.println("Chargement en Session - CATEGORIES");
        return articleVenduService.consulterCategories();
    }

    @PostMapping("/creer-vente")
    public String creerVente(@ModelAttribute("articleVendu") ArticleVendu articleVendu,
                             BindingResult bindingResult,
                              @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte) {

        if(utilisateurConnecte != null && utilisateurConnecte.getNoUtilisateur() > 1) {
            System.out.println("Utilisateur connecté");

            if (!bindingResult.hasErrors()) {
                try{
                    articleVendu.setUtilisateur(utilisateurConnecte);
                    articleVenduService.creerArticleVendu(articleVendu);
                    return "redirect:/";
                } catch (BusinessException e) {
                    System.err.println(e.getKeys());
                    e.getKeys().forEach(key -> {
                        ObjectError error = new ObjectError("globalError", key);
                        bindingResult.addError(error);
                    });
                }
            }
        } else {
            System.out.println("Aucun utilisateur en session");
            ObjectError error = new ObjectError("globalError", BusinessCode.VALIDATION_UTILISATEUR);
            bindingResult.addError(error);
        }

      return "vente/view-creer-vente";
    }


}
