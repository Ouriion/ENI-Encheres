package eni.encheres.controller;

import eni.encheres.bll.message.MessageService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Message;
import eni.encheres.bo.Utilisateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    public String getFormMessage(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("newMessage", new Message());
        redirectAttributes.addFlashAttribute("destinataires", utilisateurService.getAllUsers());
        return "redirect:/messagerie";
    }

    @GetMapping("message")
    public String getMessage(
            RedirectAttributes redirectAttributes,
            @RequestParam("id") String idMessage
    ) {
        messageService.setLu(Integer.parseInt(idMessage));
        redirectAttributes.addFlashAttribute("readMessage", messageService.getMessageById(Integer.parseInt(idMessage)));
        return "redirect:/messagerie";
    }

}
