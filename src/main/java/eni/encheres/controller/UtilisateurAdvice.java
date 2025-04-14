package eni.encheres.controller;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

/**
 * Classe qui permet l'injection du modelAttribute "utilisateurConnecte" dans tous les controlleurs du projet
 */
@ControllerAdvice
@SessionAttributes("utilisateurConnecte")
public class UtilisateurAdvice {

    private final UtilisateurService utilisateurService;

    public UtilisateurAdvice(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte(@AuthenticationPrincipal UserDetails userDetails) {
        return userDetails == null ? new Utilisateur() : utilisateurService.getUserByPseudo(userDetails.getUsername());
    }
}
