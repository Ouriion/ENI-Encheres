package eni.encheres.bll.utilisateur;

import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface UtilisateurService {

    Utilisateur getUserByPseudo(String pseudo);
    Utilisateur getUserById(long noUtilisateur);
    void createUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException;
    void updateUserCredit(Utilisateur utilisateur, float nouveauCredit);
    void deleteUser(Long idUtilisateur);
    void updateUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException;
    void desactivateUser(long userId);
    void reactivateUser(long userId);
    List<Utilisateur> getAllUsers();
}
