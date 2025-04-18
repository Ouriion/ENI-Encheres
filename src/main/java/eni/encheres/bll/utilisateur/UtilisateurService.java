package eni.encheres.bll.utilisateur;

import eni.encheres.bo.CarteBancaire;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface UtilisateurService {
    Utilisateur getUserByPseudo(String pseudo);
    Utilisateur getUserById(long noUtilisateur);
    Utilisateur getUserByEmail(String email);
    List<Utilisateur> getAllUsers();
    List<Utilisateur> getAllAdmins();
    void createUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException;
    void updateUserCredit(Utilisateur utilisateur, float nouveauCredit);
    void updateUserCreditAfterPaiement(Utilisateur utilisateur, CarteBancaire carteBancaire) throws BusinessException;
    void deleteUser(Long idUtilisateur);
    void desactivateUser(long userId);
    void reactivateUser(long userId);
    void updateUser(Utilisateur utilisateur, long id, String confirmationMdp) throws BusinessException;
    void checkActualPassword(long noUtilisateur, String motDePasseActuel);
    void sendEmail(String email);
    void changePassword(Utilisateur utilisateur, String confirmationMdp, Utilisateur userForm) throws BusinessException;
}
