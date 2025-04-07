package eni.encheres.controller;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.security.Principal;

@Controller
@SessionAttributes({"utilisateurConnecte"})
public class LoginController {

    private final UtilisateurService utilisateurService;

    public LoginController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @ModelAttribute("utilisateurConnecte")
    public Utilisateur utilisateurConnecte() {
        return new Utilisateur();
    }

    @GetMapping("/login")
    String displayLoginForm() {
         return "login/login";
    }

    @GetMapping("/loginSuccess")
    String loginSuccess(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Principal principal
    ) {
        String pseudo = principal.getName();

        Utilisateur user = utilisateurService.getUser(pseudo);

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

        System.out.println("Utilisateur connecté : " + utilisateurConnecte.getPseudo());

        return "redirect:/";
    }



}
