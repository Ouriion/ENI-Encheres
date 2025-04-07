package eni.encheres.bll.utilisateur.impl;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.utilisateur.UtilisateurDAO;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurDAO utilisateurDAO;

    public UtilisateurServiceImpl(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    @Override
    public Utilisateur getUser(String pseudo) {
        return utilisateurDAO.findUser(pseudo);
    }
}
