package eni.encheres.controller;

import eni.encheres.bll.message.MessageService;
import eni.encheres.bo.Utilisateur;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

/**
 * Classe qui permet l'injection du modelAttribute "countMessage" dans tous les controlleurs du projet
 */
@ControllerAdvice
@SessionAttributes("countMessage")
public class MessageAdvice {

    private final MessageService messageService;

    public MessageAdvice(MessageService messageService) {
        this.messageService = messageService;
    }

    @ModelAttribute("countMessage")
    public int countMessage(@ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte) {
        return utilisateurConnecte == null ? 0 : messageService.getCountToReadByRecipient(utilisateurConnecte.getNoUtilisateur());
    }
}