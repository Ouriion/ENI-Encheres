package eni.encheres.controller.converter;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToUtilisateurConverter implements Converter<String, Utilisateur> {

    private UtilisateurService utilisateurService;

    public StringToUtilisateurConverter(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @Override
    public Utilisateur convert(String id) {
        System.out.println("Convert - " + id);
        return utilisateurService.getUserById(Long.parseLong(id));
    }
}
