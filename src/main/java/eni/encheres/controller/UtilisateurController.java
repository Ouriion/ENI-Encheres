package eni.encheres.controller;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@SessionAttributes({"utilisateurConnecte"})
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("/login")
    String displayLoginForm() {
         return "utilisateur/login";
    }

    @GetMapping("/loginSuccess")
    String loginSuccess(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Principal principal
    ) {
        String pseudo = principal.getName();

        Utilisateur user = utilisateurService.getUserByPseudo(pseudo);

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

    @GetMapping("/register")
    String displayRegisterForm( Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "utilisateur/register";
    }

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
                e.getKeys().forEach(key -> {
                    ObjectError objectError = new ObjectError("globalError", key);
                    result.addError(objectError);
                });
                return "utilisateur/register";
            }
        }
    }

    @GetMapping("/deleteUser")
    String deleteUser(
            @RequestParam("id") Long idUtilisateur
    ) {
        utilisateurService.deleteUser(idUtilisateur);
        return "redirect:/";
    }

    @GetMapping("/profile")
    String displayProfile(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        if(utilisateurConnecte.getPseudo() == null) {
            return "utilisateur/login";
        }
        Utilisateur user = utilisateurService.getUserByPseudo(utilisateurConnecte.getPseudo());
        model.addAttribute("utilisateur", user);
        return "utilisateur/displayProfile";
    }

    @GetMapping("/profile/modify")
    public String editForm(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        System.out.println("modify " + utilisateurConnecte.getNoUtilisateur());
        Utilisateur user = utilisateurService.getUserById(utilisateurConnecte.getNoUtilisateur());
        model.addAttribute("utilisateur", user);
        return "utilisateur/modifyProfile";

    }

    @PostMapping("/modifyProfile")
    public String updateUser(
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            @RequestParam("confirmationMdp") String confirmationMdp,
            @RequestParam("noUtilisateur") Long noUtilisateur,
            @RequestParam("motDePasseActuel") String motDePasseActuel,
            BindingResult result
    ) {
        System.out.println("modifié : " + utilisateur);
        if (result.hasErrors()) {
            return "utilisateur/login";
        }
        try {
            utilisateurService.checkActualPassword(utilisateur.getNoUtilisateur(), motDePasseActuel);
            utilisateurService.updateUser(utilisateur, noUtilisateur, confirmationMdp);
            return "redirect:/";
        } catch (BusinessException e) {
            e.getKeys().forEach(key -> {
                ObjectError objectError = new ObjectError("globalError", key);
                result.addError(objectError);
            });
            return "utilisateur/modifyProfile";
            }
        }
   }

