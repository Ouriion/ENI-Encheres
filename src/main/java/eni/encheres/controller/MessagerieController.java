package eni.encheres.controller;

import eni.encheres.bll.message.MessageService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Message;
import eni.encheres.bo.Utilisateur;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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
        return "messagerie/view-list-messages.html";
    }

    @GetMapping("nouveau-message")
    public String getFormMessage(
            RedirectAttributes redirectAttributes,
            @RequestParam(value = "re", required = false) String reponse
    ) {
        Message message = new Message();
        if(reponse != null) {
            message.setSujet("Re : " + reponse);
        }
        redirectAttributes.addFlashAttribute("newMessage", message);
        redirectAttributes.addFlashAttribute("destinataires", utilisateurService.getAllUsers());
        return "redirect:/messagerie";
    }

    @PostMapping("nouveau-message")
    public String nouveauMessage(
            @ModelAttribute("utilisateurConnecte") Utilisateur connected,
            @ModelAttribute("newMessage") Message newMessage
    ) {
        Utilisateur expediteur = utilisateurService.getUserById(connected.getNoUtilisateur());
        newMessage.setSender(expediteur);
        messageService.sendMessage(newMessage);
        System.out.println("Message envoyé : '" + newMessage.getSujet() + "' de " + newMessage.getSender().getPseudo() + " à " + newMessage.getRecipient().getPseudo());
        return "redirect:/messagerie";
    }

    @GetMapping("message")
    public String getMessage(
            RedirectAttributes redirectAttributes,
            @RequestParam("id") String idMessage,
            @ModelAttribute("countMessage") int countMessage
    ) {
        if(idMessage == null || idMessage.isEmpty()) {
            return "redirect:/messagerie";
        }
        messageService.setLu(Integer.parseInt(idMessage));
        redirectAttributes.addFlashAttribute("readMessage", messageService.getMessageById(Integer.parseInt(idMessage)));
        return "redirect:/messagerie";
    }

}
