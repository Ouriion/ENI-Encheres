package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@SessionAttributes({"utilisateurConnecte"})
public class UtilisateurController {

    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;

    public UtilisateurController(UtilisateurService utilisateurService, ArticleVenduService articleVenduService) {
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
    }

    // Methode qui crée l'utilisateur après la connexion
    @GetMapping("/loginSuccess")
    String loginSuccess(
            @AuthenticationPrincipal UserDetails userDetails,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte
    ) {
        userDetails.getAuthorities().forEach(System.out::println);
        Utilisateur user = utilisateurService.getUserByPseudo(userDetails.getUsername());

        utilisateurConnecte.setNoUtilisateur(user.getNoUtilisateur());
        utilisateurConnecte.setPseudo(user.getPseudo());
        utilisateurConnecte.setNom(user.getNom());
        utilisateurConnecte.setPrenom(user.getPrenom());
        utilisateurConnecte.setEmail(user.getEmail());
        utilisateurConnecte.setTelephone(user.getTelephone());
        utilisateurConnecte.setRue(user.getRue());
        utilisateurConnecte.setCodePostal(user.getCodePostal());
        utilisateurConnecte.setVille(user.getVille());
        utilisateurConnecte.setCredit(user.getCredit());
        utilisateurConnecte.setAdministrateur(user.isAdministrateur());

        System.out.println("Utilisateur connecté : " + user.getPseudo());

        return "redirect:/";
    }

    // Affiche le formulaire d'inscription
    @GetMapping("/register")
    String displayRegisterForm( Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "utilisateur/register";
    }

    // Envoie les données du formulaire d'inscription
    @PostMapping("/register")
    String registerUser(
            @ModelAttribute("confirmationMdp") String confirmationMdp,
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            BindingResult result
    ) {
        if(result.hasErrors()) {
            return "utilisateur/register";
        } else {
            try {
                utilisateur.setCredit(10);
                utilisateur.setAdministrateur(false);
                utilisateurService.createUser(utilisateur, confirmationMdp);
                return "redirect:/";
            } catch (BusinessException e) {
                System.out.println("Error 1" + e.getKeys());
                e.getKeys().forEach(key -> {
                    ObjectError objectError = new ObjectError("globalError", key);
                    result.addError(objectError);
                });
                System.out.println("Error 2" + result.getAllErrors());
                return "utilisateur/register";
            }
        }
    }

    // Supprime un compte
    @GetMapping("/delete-user")
    String deleteUser(
            @RequestParam("id") Long idUtilisateur
    ) {
        utilisateurService.deleteUser(idUtilisateur);
        return "redirect:/";
    }

    // Affiche mon profil
    @GetMapping("/my-profile")
    String displayProfile(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        Utilisateur user = utilisateurService.getUserByPseudo(utilisateurConnecte.getPseudo());
        model.addAttribute("user", user);
        return "utilisateur/display-profile";
    }

    // Affiche le profil d'un autre utilisateur
    @GetMapping("/profile")
    String displayProfileUser(
            Model model,
            @RequestParam(name="user", required = true, defaultValue = "") String pseudo
            ) {
        if(pseudo.isBlank()) {
            return "redirect:/";
        }
        Utilisateur user = utilisateurService.getUserByPseudo(pseudo);
        model.addAttribute("user", user);
        List<ArticleVendu> articleVendus = articleVenduService.consulterArticlesParVendeurEnCours(user.getNoUtilisateur());
        model.addAttribute("articles", articleVendus);
        return "utilisateur/display-profile";
    }

}
