package eni.encheres.controller;

import eni.encheres.bll.message.MessageService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Message;
import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/messagerie")
public class MessagerieController {

    private final UtilisateurService utilisateurService;
    private final MessageService messageService;

    public MessagerieController(UtilisateurService utilisateurService, MessageService messageService) {
        this.utilisateurService = utilisateurService;
        this.messageService = messageService;
    }

    @GetMapping()
    public String getMessagerie(
            Model model,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte
    ) {
        model.addAttribute("sent", messageService.getMessagesBySender(utilisateurConnecte.getNoUtilisateur()));
        model.addAttribute("received", messageService.getMessagesByRecipient(utilisateurConnecte.getNoUtilisateur()));
        return "messagerie/view-messagerie.html";
    }

    @GetMapping("nouveau-message")
    public String getFormMessage(
            RedirectAttributes redirectAttributes,
            @RequestParam(value = "sujet", required = false) String sujet,
            @RequestParam(value = "destinataire", required = false) String destinataireId,
            @RequestParam(value = "type", required = false) String typeSujet,
            @RequestParam(value = "list", required = false) String listDestinataires
    ) {
        Message message = new Message();
        if(sujet != null) {
            String textSujet = "";
            if(typeSujet != null) {
                if(typeSujet.equals("re")){
                    textSujet = "Re : ";
                } else if(typeSujet.equals("apropos")){
                    textSujet = "À propos de votre article : ";
                }
            }
            message.setSujet(textSujet + sujet);
        }
        if(destinataireId != null) {
            message.setRecipient(utilisateurService.getUserById(Integer.parseInt(destinataireId)));
        }
        redirectAttributes.addFlashAttribute("newMessage", message);
        if(listDestinataires != null) {
            if(listDestinataires.equals("admins")) {
                redirectAttributes.addFlashAttribute("list", listDestinataires);
                redirectAttributes.addFlashAttribute("destinataires", utilisateurService.getAllAdmins());
            }
        } else {
            redirectAttributes.addFlashAttribute("destinataires", utilisateurService.getAllUsers());
        }
        return "redirect:/messagerie";
    }

    @PostMapping("nouveau-message")
    public String nouveauMessage(
            @ModelAttribute("utilisateurConnecte") Utilisateur connected,
            @RequestParam("sentMessageDestinataire") String sentMessageDestinataire,
            @ModelAttribute("newMessage") Message newMessage,
            RedirectAttributes redirectAttributes) {
        Utilisateur expediteur = utilisateurService.getUserById(connected.getNoUtilisateur());
        Utilisateur destinataire = utilisateurService.getUserById(Integer.parseInt(sentMessageDestinataire));
        newMessage.setSender(expediteur);
        newMessage.setRecipient(destinataire);
        messageService.sendMessage(newMessage);
        System.out.println("Message envoyé : '" + newMessage.getSujet() + "' de " + newMessage.getSender().getPseudo() + " à " + newMessage.getRecipient().getPseudo());
        redirectAttributes.addFlashAttribute("success", true);
        redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.message");
        return "redirect:/messagerie";
    }

    @GetMapping("message")
    public String getMessage(
            RedirectAttributes redirectAttributes,
            @RequestParam(value = "id", required = true, defaultValue = "-1") String idMessage
    ) {
        if(idMessage == null || idMessage.isEmpty() || idMessage.equals("-1")) {
            return "redirect:/messagerie";
        }
        messageService.setLu(Integer.parseInt(idMessage));
        redirectAttributes.addFlashAttribute("readMessage", messageService.getMessageById(Integer.parseInt(idMessage)));
        return "redirect:/messagerie";
    }

}
