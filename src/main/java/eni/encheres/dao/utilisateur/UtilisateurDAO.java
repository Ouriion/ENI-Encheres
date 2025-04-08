package eni.encheres.dao.utilisateur;

import eni.encheres.bo.Utilisateur;

public interface UtilisateurDAO {

    Utilisateur findUser(String pseudo);

}
