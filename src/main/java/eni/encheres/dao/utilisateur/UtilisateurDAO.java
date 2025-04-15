package eni.encheres.dao.utilisateur;

import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessException;

import java.util.List;
import java.util.Map;

public interface UtilisateurDAO {
    Utilisateur findUserByPseudo(String pseudo);
    Utilisateur findUserById(long noUtilisateur);
    Utilisateur findUserByEmail(String email);
    List<String> getAllUsernames();
    List<String> getAllEmails();
    void insertUser(Utilisateur utilisateur);
    void updateUserCredit(Utilisateur utilisateur);
    void updateUser(Utilisateur utilisateur);
    void updateUserPassword(Utilisateur utilisateur);
    void deleteUser(Long idUtilisateur);
    void desactivateUser(long userId);
    void reactivateUser(long userId);
    List<Utilisateur> findAll();
    void sendEmail(String email) throws BusinessException;
}
