package eni.encheres.bll.utilisateur;

import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;

public interface UtilisateurService {

    Utilisateur getUser(String pseudo);
    void createUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException;
    void deleteUser(Long idUtilisateur);
}
