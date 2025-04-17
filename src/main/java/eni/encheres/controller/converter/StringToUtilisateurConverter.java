package eni.encheres.controller.converter;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToUtilisateurConverter implements Converter<String, Utilisateur> {
    // Injection des services
    private UtilisateurService service;

    public StringToUtilisateurConverter(UtilisateurService service) {
        this.service = service;
    }

    @Override
    public Utilisateur convert(String id) {
        int theId = Integer.parseInt(id);
        System.out.println(theId);
        System.out.println(service.getUserById(theId));
        return service.getUserById(theId);
    }
}


