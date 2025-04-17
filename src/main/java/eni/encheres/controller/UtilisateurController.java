package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.CarteBancaire;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.SQLOutput;

import static eni.encheres.exception.BusinessCode.VALIDATION_CARTECREDIT_PAIEMENT_INFOS;

@Controller
public class UtilisateurController {

    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;

    public UtilisateurController(UtilisateurService utilisateurService, ArticleVenduService articleVenduService) {
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
    }

    @GetMapping("/login")
    String displayLoginForm(
            @CookieValue(name = "rememberedUsername", defaultValue = "") String rememberedUsername,
            Model model
    ) {
        model.addAttribute("username", rememberedUsername);
        model.addAttribute("rememberMeChecked", !rememberedUsername.isEmpty());
        return "utilisateur/login";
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
            RedirectAttributes redirectAttributes,
            BindingResult result
    ) {
        if(result.hasErrors()) {
            return "utilisateur/register";
        } else {
            try {
                utilisateur.setCredit(10);
                utilisateur.setAdministrateur(false);
                utilisateurService.createUser(utilisateur, confirmationMdp);

                redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.register");
                redirectAttributes.addFlashAttribute("success", true);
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

    // Supprime un compte
    @GetMapping("/delete-user")
    String deleteUser(
            @RequestParam("id") Long idUtilisateur
    ) {
        utilisateurService.deleteUser(idUtilisateur);
        return "redirect:/";
    }

    @GetMapping("/my-profile")
    String displayMyProfile(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte
    ) {
        Utilisateur user = utilisateurService.getUserByPseudo(utilisateurConnecte.getPseudo());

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
        utilisateurConnecte.setActif(user.isActif());

        if(utilisateurConnecte.getPseudo() == null) {
            return "utilisateur/login";
        }
        return "utilisateur/display-profile";
    }

    @GetMapping("/profile")
    String displayProfile(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @RequestParam(name = "user", required = false) String pseudo,
            Model model
    ) {
        if(utilisateurConnecte.getPseudo() == null || !(utilisateurConnecte.getPseudo().equals(pseudo))) {
            model.addAttribute("uploadPath", "ImageUpload/");
            Utilisateur user = utilisateurService.getUserByPseudo(pseudo);
            model.addAttribute("user", user);
            model.addAttribute("articles", articleVenduService.consulterArticlesParVendeurEnCours(user.getNoUtilisateur()));
            return "utilisateur/display-profile";
        } else {
            return "redirect:/my-profile";
        }

    }

    @GetMapping("/profile/modify")
    public String editForm(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        Utilisateur user = utilisateurService.getUserById(utilisateurConnecte.getNoUtilisateur());
        model.addAttribute("utilisateur", user);
        return "utilisateur/modify-profile";
    }

    @PostMapping("/modifyProfile")
    public String updateUser(
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            @RequestParam("confirmationMdp") String confirmationMdp,
            @RequestParam("noUtilisateur") Long noUtilisateur,
            @RequestParam("motDePasseActuel") String motDePasseActuel,
            BindingResult result
    ) {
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
            return "utilisateur/modify-profile";
            }
        }

    @GetMapping("/find-password")
    public String emailForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "utilisateur/find-password";
    }

    @PostMapping("/find-password")
    public String sendEmail(
            @RequestParam("email") String email,
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "utilisateur/find-password";
        }
        utilisateurService.sendEmail(email);
        model.addAttribute("infoMessage", "eni-encheres.findPassword.infoMessage");
        return "utilisateur/find-password";
    }

    @GetMapping("/reset-password/{id}")
    public String passwordForm(
            @PathVariable Long id, Model model) {
        Utilisateur utilisateur = utilisateurService.getUserById(id);
        model.addAttribute("utilisateur", utilisateur);
        return "utilisateur/reset-password";

    }

    @PostMapping("/reset-password/{id}")
    public String resetPassword(
            @PathVariable("id") Long id,
            @ModelAttribute("utilisateur") Utilisateur utilisateur,
            @RequestParam("confirmationMdp") String confirmationMdp,
            BindingResult result,
            Model model
    ){
        if (result.hasErrors()) {
            return "utilisateur/login";
        }
        try {
            Utilisateur user = utilisateurService.getUserById(id);
            utilisateurService.changePassword(user, confirmationMdp, utilisateur);
            model.addAttribute("infoMessage", "eni-encheres.changePassword.infoMessage");
            return "utilisateur/reset-password";
        } catch (BusinessException e) {
            e.getKeys().forEach(key -> result.addError(new ObjectError("globalError", key)));
        }
        return "redirect:/login";
    }

    @GetMapping("/reload-credit")
    public String reloadCredit(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        Utilisateur user = utilisateurService.getUserById(utilisateurConnecte.getNoUtilisateur());
        model.addAttribute("utilisateur", user);
        model.addAttribute("carteBancaire", new CarteBancaire());
        return "utilisateur/reload-credit";
    }

    @PostMapping("/reload-credit")
    public String processPaiement(
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @Valid @ModelAttribute CarteBancaire carteBancaire,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            @RequestParam("montant") float montant,
            Model model
    ) {
        Utilisateur user = utilisateurService.getUserById(utilisateurConnecte.getNoUtilisateur());
        model.addAttribute("utilisateur", user);
        model.addAttribute("carteBancaire", carteBancaire);
        if (result.hasErrors()) {
            model.addAttribute("err", "Vos informations sont incorrectes");
            return "utilisateur/reload-credit";
        }
        try {
            utilisateurService.updateUserCreditAfterPaiement(user, carteBancaire, montant);
            redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.achat-credit-success");
            redirectAttributes.addFlashAttribute("success", true);
            System.out.println(carteBancaire);
            // Update du crédit de l'utilisateur connecté
            utilisateurConnecte.setCredit(user.getCredit());
            return "redirect:/my-profile";
        } catch (BusinessException e) {
            e.getKeys().forEach(key -> {
                ObjectError objectError = new ObjectError("globalError", key);
                result.addError(objectError);
            });
            return "redirect:/login";
        }
    }
}

